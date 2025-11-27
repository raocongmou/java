package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.anyline.metadata.Column;
import org.anyline.metadata.Table;
import org.anyline.metadata.View;
import org.anyline.proxy.ServiceProxy;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.RolelimitColumn;
import org.dromara.system.domain.vo.RolelimitColumnVo;
import org.dromara.system.mapper.RolelimitColumnMapper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.RolelimitTableandviewBo;
import org.dromara.system.domain.vo.RolelimitTableandviewVo;
import org.dromara.system.domain.RolelimitTableandview;
import org.dromara.system.mapper.RolelimitTableandviewMapper;
import org.dromara.system.service.IRolelimitTableandviewService;

import java.util.*;

/**
 * 角色数据权限信息Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-16
 */
@RequiredArgsConstructor
@Service
public class RolelimitTableandviewServiceImpl implements IRolelimitTableandviewService {

    private final RolelimitTableandviewMapper baseMapper;
    private final RolelimitColumnMapper rolelimitColumnMapper;

    private static final String[] TABLE_IGNORE = new String[]{"sj_", "act_", "flw_", "gen_"};
    /**
     * 查询角色数据权限信息
     *
     * @param roletableId 主键
     * @return 角色数据权限信息
     */
    @Override
    public HashMap<String, Object> queryById(Long roletableId){
        QueryWrapper<RolelimitTableandviewVo> qw1 = new QueryWrapper<RolelimitTableandviewVo>();
        qw1.eq("a.roletable_id", roletableId);

//        RolelimitTableandviewVo rolelimitTableandviewVo = baseMapper.selectVoById(roletableId);

        RolelimitTableandviewVo dict = baseMapper.selectVoWithRoleById(qw1);

        QueryWrapper<RolelimitColumn> qw = new QueryWrapper<RolelimitColumn>();
        qw.eq("roletable_id", dict.getRoletableId());
        List<RolelimitColumnVo> rolelimitColumnVos = rolelimitColumnMapper.selectVoList(qw);

        HashMap<String, Object> mp = MapUtil.newHashMap();
        mp.put("info", dict);
        mp.put("rows", rolelimitColumnVos);
        return mp;
    }

    /**
     * 分页查询角色数据权限信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 角色数据权限信息分页列表
     */
    @Override
    public TableDataInfo<RolelimitTableandviewVo> queryPageList(RolelimitTableandviewBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<RolelimitTableandview> lqw = buildQueryWrapper(bo);
        Page<RolelimitTableandviewVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的角色数据权限信息列表
     *
     * @param bo 查询条件
     * @return 角色数据权限信息列表
     */
    @Override
    public List<RolelimitTableandviewVo> queryList(RolelimitTableandviewBo bo) {
        LambdaQueryWrapper<RolelimitTableandview> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<RolelimitTableandview> buildQueryWrapper(RolelimitTableandviewBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<RolelimitTableandview> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getDataName()), RolelimitTableandview::getDataName, bo.getDataName());
        lqw.like(StringUtils.isNotBlank(bo.getTableName()), RolelimitTableandview::getTableName, bo.getTableName());
        lqw.eq(bo.getDataroleId() != null, RolelimitTableandview::getDataroleId, bo.getDataroleId());
        return lqw;
    }

    /**
     *
     * @return
     */
    @DSTransactional
    @DS("#dataName")
    @Override
    public Boolean insertTableandview(HashMap<String, Object> param, String dataName){
        Dict paramdict = Dict.parse(param);
        String tableName = paramdict.getStr("tableName");
        RolelimitTableandviewBo bo = new RolelimitTableandviewBo();
        bo.setDataName(dataName);
        bo.setTableName(tableName);
        bo.setDataroleId(paramdict.getLong("dataroleId"));
        bo.setTableComment(paramdict.getStr("tableComment"));
        this.insertByBo(bo);
        //添加附表信息 rolelimit_column

        List<Dict> tableColumns = this.selectDbTableColumnsByName(tableName, dataName);
        List<RolelimitColumn> saveColumns = new ArrayList<>();
        Integer index = 0;
        for (Dict column : tableColumns) {
            RolelimitColumn bean = BeanUtil.toBean(column, RolelimitColumn.class);
            bean.setRoletableId(bo.getRoletableId());
            index +=1;
            bean.setSort(index.longValue());
            saveColumns.add(bean);
        }
        if (CollUtil.isNotEmpty(saveColumns)) {
            rolelimitColumnMapper.insertBatch(saveColumns);
        }



        return true;

    }

    /**
     * 根据表名称查询列信息
     *
     * @param tableName 表名称
     * @param dataName  数据源名称
     * @return 列信息
     */
    @DS("#dataName")
    @Override
    public List<Dict> selectDbTableColumnsByName(String tableName, String dataName) {
        LinkedHashMap<String, Column> columns = ServiceProxy.metadata().columns(tableName);
        List<Dict> tableColumns = new ArrayList<>();
        columns.forEach((columnName, column) -> {
            Dict dicttemp = Dict.create();
            dicttemp.set("columnName", column.getName());
            dicttemp.set("columnComment", column.getComment());
            dicttemp.set("columnType", column.getTypeName().toLowerCase());
//            dicttemp.set("column_name")
            tableColumns.add(dicttemp);
        });
        return tableColumns;
    }


    /**
     * 新增角色数据权限信息
     *
     * @param bo 角色数据权限信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(RolelimitTableandviewBo bo) {
        RolelimitTableandview add = MapstructUtils.convert(bo, RolelimitTableandview.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setRoletableId(add.getRoletableId());
        }
        return flag;
    }

    /**
     * 修改角色数据权限信息
     *
     * @param bo 角色数据权限信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(RolelimitTableandviewBo bo) {
        RolelimitTableandview update = MapstructUtils.convert(bo, RolelimitTableandview.class);
        validEntityBeforeSave(update);
//        String options = JsonUtils.toJsonString(genTable.getParams());
//        genTable.setOptions(options);
//        int row = baseMapper.updateById(bo);
        int flag = 0;
        for (RolelimitColumn Column : update.getColumns()) {
            flag += rolelimitColumnMapper.updateById(Column);
        }
        return flag > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(RolelimitTableandview entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除角色数据权限信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }


    @DS("#dataName")
    @Override
    public Page<Dict> selectPageDbListForRole(PageQuery pageQuery, String dataName, Dict genTable) {
        String tableName = genTable.getStr("tableName");
//        String tableComment = genTable.getTableComment();
        Dict tablesMap = null;
        String type = genTable.getStr("type");
        if (type.equals("view")) {
            LinkedHashMap<String, View> views = ServiceProxy.metadata().views();
            if (MapUtil.isEmpty(views)){
                return new Page<Dict>();
            }
            tablesMap = Dict.parse(views);
        } else if (type.equals("table")) {
            LinkedHashMap<String, Table> tables = ServiceProxy.metadata().tables();
            if (MapUtil.isEmpty(tables)){
                return new Page<Dict>();
            }
            tablesMap = Dict.parse(tables);
        } else {
            return new Page<Dict>();
        }

        if (MapUtil.isEmpty(tablesMap)) {
            return new Page<Dict>();
        }
        List<String> tableNames = baseMapper.selectRoleTableNameList(genTable.getStr("dataName"),genTable.getLong("dataRoleId"));

        String[] tableArrays;
        if (CollUtil.isNotEmpty(tableNames)) {
            tableArrays = tableNames.toArray(new String[0]);
        } else {
            tableArrays = new String[0];
        }


        List<Dict> list = tablesMap.values().stream()
            .filter((x) -> {
                Dict bean = BeanUtil.toBean(x, Dict.class);
                return !StringUtils.containsAnyIgnoreCase(bean.getStr("name"), TABLE_IGNORE);


            })
            .filter(x -> {
                if (CollUtil.isEmpty(tableNames)) {
                    return true;
                }
                Dict bean = BeanUtil.toBean(x, Dict.class);
                return !StringUtils.equalsAnyIgnoreCase(bean.getStr("name"), tableArrays);

            })
            .filter(x -> {
                boolean nameMatches = true;
                boolean commentMatches = true;
                // 进行表名称的模糊查询
                if (StringUtils.isNotBlank(tableName)) {
                    Dict bean = BeanUtil.toBean(x, Dict.class);
                    nameMatches = StringUtils.containsIgnoreCase(bean.getStr("name"), tableName);


                }
//                // 进行表描述的模糊查询
//                if (StringUtils.isNotBlank(tableComment)) {
//                    commentMatches = StringUtils.containsIgnoreCase(x.getComment(), tableComment);
//                }
                // 同时匹配名称和描述
                return nameMatches;
            })
            .map(x -> {
                Dict bean = BeanUtil.toBean(x, Dict.class);
                Dict mp = new Dict();
                mp.put("tableName", bean.getStr("name"));
                mp.put("tableComment", bean.getStr("comment"));
                return mp;

            }).toList();

        Page<Dict> page = pageQuery.build();
        page.setTotal(list.size());
        // 手动分页 set数据
        page.setRecords(CollUtil.page((int) page.getCurrent() - 1, (int) page.getSize(), list));

        return page;
    }


    /**
     * 导入表结构到字段rolelimit_column表
     * @param table  表名
     * @param type  view 视图  table 表
     * @param dataName  数据源
     */
    @DSTransactional
    @Override
    public void importcolumn(String table, String type, String dataName) {
        Long operId = LoginHelper.getUserId();
        try {

            Dict tabledict = null;
            if (type.equals("view")) {
                tabledict = Dict.parse(ServiceProxy.metadata().view(table));
            } else if (type.equals("table")) {
                tabledict = Dict.parse(ServiceProxy.metadata().table(table));
           }
            String tableName = tabledict.getStr("table_name");
//            GenUtils.initTable(table, operId);
            RolelimitTableandviewBo rolelimitTableandviewBo = new RolelimitTableandviewBo();
            rolelimitTableandviewBo.setDataName(dataName);

//            RolelimitTableandviewBo rolelimitTableandviewBo = new RolelimitTableandviewBo();
//            rolelimitTableandviewBo.setDataName(dataName);
//            rolelimitTableandviewBo.setTableName(tablename);
//            rolelimitTableandviewBo.setRoleId(operId);
//            int row = baseMapper.insert(table);
//            if (row > 0) {
//                // 保存列信息
//                List<GenTableColumn> genTableColumns = SpringUtils.getAopProxy(this).selectDbTableColumnsByName(tableName, dataName);
//                List<GenTableColumn> saveColumns = new ArrayList<>();
//                for (GenTableColumn column : genTableColumns) {
//                    GenUtils.initColumnField(column, table);
//                    saveColumns.add(column);
//                }
//                if (CollUtil.isNotEmpty(saveColumns)) {
//                    genTableColumnMapper.insertBatch(saveColumns);
//                }
//            }
        } catch (Exception e) {
            throw new ServiceException("导入失败：" + e.getMessage());
        }
    }

}
