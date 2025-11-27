package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.json.JSONUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.DataPermissionsNet;
import org.dromara.system.domain.DataPermissionsOnlyuser;
import org.dromara.system.domain.SysUserDatarole;
import org.dromara.system.domain.bo.DataPermissionsNetBo;
import org.dromara.system.domain.vo.DataPermissionsNetVo;
import org.dromara.system.service.IDataPermissionsNetService;
import org.dromara.system.service.IDataPermissionsOnlyuserService;
import org.dromara.system.service.ISysUserDataroleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.DataPermissionsBo;
import org.dromara.system.domain.vo.DataPermissionsVo;
import org.dromara.system.domain.DataPermissions;
import org.dromara.system.mapper.DataPermissionsMapper;
import org.dromara.system.service.IDataPermissionsService;

import java.util.*;

/**
 * 数据权限关联Service业务层处理
 *
 * @author Xsx
 * @date 2024-12-24
 */
@RequiredArgsConstructor
@Service
public class DataPermissionsServiceImpl implements IDataPermissionsService {

    private final DataPermissionsMapper baseMapper;

    @Autowired
    protected ISysUserDataroleService sysUserDataroleService;

    @Autowired
    protected IDataPermissionsOnlyuserService PermissionsOnlyuserService;

    @Autowired
    protected IDataPermissionsNetService permissionsNetService;

    /**
     * 联动插入
     * @param bo
     * @return
     */
    @Override
    public Boolean insertMerge(DataPermissionsBo bo){
        //添加关联 可以是重复的，只要最终表的记录不重复即可
        Boolean b = this.insertByBo(bo);

        ArrayList<DataPermissionsOnlyuser> dpus = new ArrayList<>();
        //1. 首先判断是否是角色方式
        if (bo.getType() == 0) {
//            2.根据角色查询用户id
            LambdaQueryWrapper<SysUserDatarole> lw = new LambdaQueryWrapper<>();
            lw.eq(SysUserDatarole::getDataroleId,bo.getDataroleId());

            List<HashMap> list1 = JSONUtil.toList(JSONUtil.parseArray(sysUserDataroleService.list(lw)), HashMap.class);
            List<Object> userIdlist = CollUtil.getFieldValues(list1, "userId");

            //组合
            for (Object uid : userIdlist) {
                DataPermissionsOnlyuser temp = new DataPermissionsOnlyuser();
                temp.setUserId(Convert.toLong(uid));
                temp.setCompanyId(bo.getCompanyId());
                temp.setDeptId(bo.getDeptId());
                temp.setProjectId(bo.getProjectId());
                temp.setDataobject(bo.getDataobject());
                dpus.add(temp);
            }

        }else{
//            3.单独用户添加
            DataPermissionsOnlyuser temp = new DataPermissionsOnlyuser();
            temp.setUserId(bo.getUserId());
            temp.setCompanyId(bo.getCompanyId());
            temp.setDeptId(bo.getDeptId());
            temp.setProjectId(bo.getProjectId());
            temp.setDataobject(bo.getDataobject());
            dpus.add(temp);
        }
//        4.添加到数据库data_permissions_onlyuser
        PermissionsOnlyuserService.insertByListAndIgnore(dpus);

//        5.添加中间主键关联表

        ArrayList<DataPermissionsNet> arraysnet = new ArrayList<>();
        for (DataPermissionsOnlyuser dpu : dpus) {
            DataPermissionsOnlyuser dptemp = PermissionsOnlyuserService.queryByweiyi(dpu);
            DataPermissionsNet dataPermissionsNet = new DataPermissionsNet();
            dataPermissionsNet.setPermissionsuId(dptemp.getPermissionsuId());
            dataPermissionsNet.setPermissionsId(bo.getPermissionsId());
            arraysnet.add(dataPermissionsNet);

        }
        //插入到中间net表
        permissionsNetService.insertByListAndReplace(arraysnet);
        return b;
    }

    /**
     * 联动删除
     *
     * @param ids
     * @return
     */
    @Override
    public Boolean removeMerge(Long[] ids){
        for (Long id : ids) {
            //1. 首先查询net表
            DataPermissionsNetBo tempdpnet = new DataPermissionsNetBo();
            tempdpnet.setPermissionsId(id);
            List<DataPermissionsNetVo> tempnetlist = permissionsNetService.queryList(tempdpnet);
            for (DataPermissionsNetVo tempnet : tempnetlist) {

                LambdaQueryWrapper<DataPermissionsNet> lam = new LambdaQueryWrapper<>();
                lam.eq(DataPermissionsNet::getPermissionsuId,tempnet.getPermissionsuId());
                long count = permissionsNetService.count(lam);

                if(count ==  1){
                    //把数据 onlyuser中的数据一起删除
                    ArrayList<Long> longs = new ArrayList<>();
                    longs.add(tempnet.getPermissionsuId());
                    PermissionsOnlyuserService.deleteWithValidByIds(longs,false);


                }

                permissionsNetService.removeById(tempnet);
            }
        }


        Boolean b = this.deleteWithValidByIds(List.of(ids), true);
        return b;
    }



    /**
     * 查询数据权限关联
     *
     * @param id 主键
     * @return 数据权限关联
     */
    @Override
    public DataPermissionsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询数据权限关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限关联分页列表
     */
    @Override
    public TableDataInfo<DataPermissionsVo> queryPageList(DataPermissionsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DataPermissions> lqw = buildQueryWrapper(bo);
        Page<DataPermissionsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的数据权限关联列表
     *
     * @param bo 查询条件
     * @return 数据权限关联列表
     */
    @Override
    public List<DataPermissionsVo> queryList(DataPermissionsBo bo) {
        LambdaQueryWrapper<DataPermissions> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DataPermissions> buildQueryWrapper(DataPermissionsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DataPermissions> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, DataPermissions::getUserId, bo.getUserId());
        lqw.eq(bo.getDataroleId() != null, DataPermissions::getDataroleId, bo.getDataroleId());
        lqw.eq(bo.getType() != null, DataPermissions::getType, bo.getType());
        lqw.eq(bo.getCompanyId() != null, DataPermissions::getCompanyId, bo.getCompanyId());
        lqw.eq(bo.getProjectId() != null, DataPermissions::getProjectId, bo.getProjectId());
        lqw.eq(bo.getDeptId() != null, DataPermissions::getDeptId, bo.getDeptId());
        return lqw;
    }

    /**
     * 新增数据权限关联
     *
     * @param bo 数据权限关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DataPermissionsBo bo) {
        DataPermissions add = MapstructUtils.convert(bo, DataPermissions.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPermissionsId(add.getPermissionsId());
        }
        return flag;
    }

    /**
     * 修改数据权限关联
     *
     * @param bo 数据权限关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(DataPermissionsBo bo) {
        DataPermissions update = MapstructUtils.convert(bo, DataPermissions.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DataPermissions entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除数据权限关联信息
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
}
