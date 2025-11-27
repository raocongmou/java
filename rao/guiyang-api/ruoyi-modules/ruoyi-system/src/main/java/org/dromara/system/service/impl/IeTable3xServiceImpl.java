package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeTable3xBo;
import org.dromara.system.domain.vo.IeTable3xVo;
import org.dromara.system.domain.vo.SysDictDataVo;
import org.dromara.system.mapper.HrEmployeexMapper;
import org.dromara.system.mapper.IeTable3xMapper;
import org.dromara.system.mapper.VEmpMapper;
import org.dromara.system.service.IIeTable3xService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * SQLservice数据字典Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-06
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeTable3xServiceImpl implements IIeTable3xService {

    private final IeTable3xMapper baseMapper;

    /**
     * 查询SQLservice数据字典
     *
     * @param RefID 主键
     * @return SQLservice数据字典
     */
    @Override
    public IeTable3xVo queryById(Long RefID){
        IeTable3xVo ieTable3xVo = baseMapper.selectVoById(RefID);
        CommTools.clearStrBlankone(ieTable3xVo);
        return ieTable3xVo;
    }

    /**
     * 分页查询SQLservice数据字典列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return SQLservice数据字典分页列表
     */
    @Override
    public TableDataInfo<IeTable3xVo> queryPageList(IeTable3xBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeTable3x> lqw = buildQueryWrapper(bo);
        Page<IeTable3xVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeTable3xVo> records = result.getRecords();
        CommTools.clearStrBlank(records);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的SQLservice数据字典列表
     *
     * @param bo 查询条件
     * @return SQLservice数据字典列表
     */
    @Override
    public List<IeTable3xVo> queryList(IeTable3xBo bo) {
        LambdaQueryWrapper<IeTable3x> lqw = buildQueryWrapper(bo);
        List<IeTable3xVo> ieTable3xVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(ieTable3xVos);
        return ieTable3xVos;
    }

    private LambdaQueryWrapper<IeTable3x> buildQueryWrapper(IeTable3xBo bo) {
        LambdaQueryWrapper<IeTable3x> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getRefID() != null, IeTable3x::getRefID, bo.getRefID());
        lqw.eq(StringUtils.isNotBlank(bo.getRefObj()), IeTable3x::getRefObj, bo.getRefObj());
        lqw.like(StringUtils.isNotBlank(bo.getRefValueCode()), IeTable3x::getRefValueCode, bo.getRefValueCode());
        lqw.like(StringUtils.isNotBlank(bo.getRefvalueE()), IeTable3x::getRefvalueE, bo.getRefvalueE());
        lqw.like(StringUtils.isNotBlank(bo.getRefValue()), IeTable3x::getRefValue, bo.getRefValue());
        lqw.and(StringUtils.isNotBlank(bo.getKeyword()), wrapper -> {
            wrapper.like(IeTable3x::getRefValueCode, bo.getKeyword())
                .or()
                .like(IeTable3x::getRefvalueE, bo.getKeyword())
                .or()
                .like(IeTable3x::getRefValue, bo.getKeyword());
        });
        return lqw;
    }

    /**
     * 新增SQLservice数据字典
     *
     * @param bo SQLservice数据字典
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeTable3xBo bo) {
        IeTable3x add = MapstructUtils.convert(bo, IeTable3x.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setRefID(add.getRefID());
        }
        return flag;
    }

    /**
     * 修改SQLservice数据字典
     *
     * @param bo SQLservice数据字典
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeTable3xBo bo) {
        IeTable3x update = MapstructUtils.convert(bo, IeTable3x.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeTable3x entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除SQLservice数据字典信息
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

    @Override
    public List<SysDictDataVo> selectDictDataByType(String dictType, String iDField) {
        List<SysDictDataVo> sysDictDataVos =new ArrayList<>();
//        LambdaQueryWrapper<IeTable3x> ieTable3xLambdaQueryWrapper = new LambdaQueryWrapper<IeTable3x>()
//            .eq(IeTable3x::getRefObj, dictType)
//            .orderByAsc(IeTable3x::getRefID);
//        List<IeTable3xVo> ieTable3xVos =  baseMapper.selectVoList(ieTable3xLambdaQueryWrapper);
        List<IeTable3xVo> ieTable3xVos =  baseMapper.selectDictDataByType(dictType);

        ArrayList<String> withoutRefvalueE = CollUtil.newArrayList("RAClass");

        ieTable3xVos.forEach(ieTable3xVo -> {
            SysDictDataVo sysDictDataVo = new SysDictDataVo();
            Map<String, Object> stringObjectMap = BeanUtil.beanToMap(ieTable3xVo);
            //sysDictDataVo的dictType不在withoutRefvalueE中的时候拼接，否则不拼接
            if (!withoutRefvalueE.contains(ieTable3xVo.getRefObj())) {
                sysDictDataVo.setDictLabel((StringUtils.isNotEmpty(ieTable3xVo.getRefValue()) ? ieTable3xVo.getRefValue().trim():"")+"-"+(StringUtils.isNotEmpty(ieTable3xVo.getRefvalueE())  ? ieTable3xVo.getRefvalueE().trim():""));
            }else{
                sysDictDataVo.setDictLabel((StringUtils.isNotEmpty(ieTable3xVo.getRefValue()) ? ieTable3xVo.getRefValue().trim():""));
            }

            sysDictDataVo.setDictValue(ObjectUtil.isNull(stringObjectMap.get(iDField)) ? "" : StringUtils.isNotEmpty(stringObjectMap.get(iDField).toString()) ? stringObjectMap.get(iDField).toString().trim() : "");
            sysDictDataVos.add(sysDictDataVo);
        });
        CommTools.clearStrBlank(sysDictDataVos);
        return sysDictDataVos;
    }


    @Autowired
    private HrEmployeexMapper employeexMapper;

    @Autowired
    private VEmpMapper vEmpMapper;

    @Autowired
    private CommFuncServiceImpl commFuncService;
    @Override
    public Page<VEmp> getkehu(Long userId, VEmp bo, PageQuery pageQuery) {


        LambdaQueryWrapper<VEmp> law = buildQueryWrapperForKehu(bo);
        Page<VEmp> getkehu = employeexMapper.getkehu(pageQuery.build(),law,userId);
        CommTools.clearStrBlank(getkehu.getRecords());
        return getkehu;
    }

    /**
     * 构建查询语句 查询客户
     * @param bo
     * @return
     */
    private  LambdaQueryWrapper<VEmp> buildQueryWrapperForKehu(VEmp bo){
        LambdaQueryWrapper<VEmp> law = Wrappers.lambdaQuery(VEmp.class);

        law.eq(bo.getEmployeeid() != null, VEmp::getEmployeeid, bo.getEmployeeid());
        law.like(StrUtil.isNotBlank(bo.getEmployeename()), VEmp::getEmployeename, bo.getEmployeename());
        law.like(StrUtil.isNotBlank(bo.getEmployeeno()), VEmp::getEmployeeno, bo.getEmployeeno());
        law.eq(bo.getEmpFlag() != null, VEmp::getEmpFlag, bo.getEmpFlag());
        law.eq(VEmp::getEmployeetypeid,20);
        law.and(StringUtils.isNotBlank(bo.getKeyword()), wrapper -> {
            wrapper.like(VEmp::getEmployeename, bo.getKeyword())
                .or()
                .like(VEmp::getEmployeeno, bo.getKeyword());
        });
        return law;
    }

    @Override
    public Page<VEmp> getkehuForAll(VEmp bo, PageQuery pageQuery) {

        LambdaQueryWrapper<VEmp> law = buildQueryWrapperForKehu(bo);

        Page<VEmp> getkehu = employeexMapper.getkehuForAll(pageQuery.build(),law);
        CommTools.clearStrBlank(getkehu.getRecords());
        return getkehu;
    }

    /**
     * 获取结算员的客户
     * @param userId
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public Page<VEmp> getkehubyjiesuan(Long userId, VEmp bo, PageQuery pageQuery, Long empFlag) {

//        LambdaQueryWrapper<HrEmployeex> law = Wrappers.lambdaQuery();
//
//        law.eq(bo.getEmployeeid() != null, HrEmployeex::getEmployeeid, bo.getEmployeeid());
//        law.like(StrUtil.isNotBlank(bo.getEmployeename()), HrEmployeex::getEmployeename, bo.getEmployeename());
//        law.like(StrUtil.isNotBlank(bo.getEmployeeno()), HrEmployeex::getEmployeeno, bo.getEmployeeno());
//        law.eq(HrEmployeex::getEmployeetypeid,20);

        LambdaQueryWrapper<VEmp> law = buildQueryWrapperForKehu(bo);


        Page<VEmp> getkehu = employeexMapper.getkehubyjiesuan(pageQuery.build(),law,userId,empFlag);
        CommTools.clearStrBlank(getkehu.getRecords());
        return getkehu;
    }



    /**
     * 获取结算员
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public Page<VEmp> getjiesuanyuan(VEmp bo, PageQuery pageQuery){
        LambdaQueryWrapper<VEmp> law = Wrappers.lambdaQuery();

        law.eq(bo.getEmployeeid() != null, VEmp::getEmployeeid, bo.getEmployeeid());
        law.like(StrUtil.isNotBlank(bo.getEmployeename()), VEmp::getEmployeename, bo.getEmployeename());
        law.like(StrUtil.isNotBlank(bo.getEmployeeno()), VEmp::getEmployeeno, bo.getEmployeeno());
        law.eq(VEmp::getEmployeetypeid,21);

        law.and(StringUtils.isNotBlank(bo.getKeyword()), wrapper -> {
            wrapper.like(VEmp::getEmployeename, bo.getKeyword())
                .or()
                .like(VEmp::getEmployeeno, bo.getKeyword());
        });

        Page<VEmp> getjiesuanyuan = vEmpMapper.selectPage(pageQuery.build(),law);
        CommTools.clearStrBlank(getjiesuanyuan.getRecords());
        return getjiesuanyuan;
    }


    /**
     * 获取单证员
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public Page<VEmp> getdanzyuan(VEmp bo, PageQuery pageQuery){
        LambdaQueryWrapper<VEmp> law = Wrappers.lambdaQuery();

        law.eq(bo.getEmployeeid() != null, VEmp::getEmployeeid, bo.getEmployeeid());
        law.like(StrUtil.isNotBlank(bo.getEmployeename()), VEmp::getEmployeename, bo.getEmployeename());
        law.like(StrUtil.isNotBlank(bo.getEmployeeno()), VEmp::getEmployeeno, bo.getEmployeeno());
        law.eq(VEmp::getEmployeetypeid,22);

        law.and(StringUtils.isNotBlank(bo.getKeyword()), wrapper -> {
            wrapper.like(VEmp::getEmployeename, bo.getKeyword())
                .or()
                .like(VEmp::getEmployeeno, bo.getKeyword());
        });

        Page<VEmp> getdanzyuan = vEmpMapper.selectPage(pageQuery.build(),law);
        CommTools.clearStrBlank(getdanzyuan.getRecords());
        return getdanzyuan;
    }


    @Override
    public HashMap<String, Object> getemployeeinfo(String employeeid, String type){

        if (ObjectUtil.isEmpty(employeeid)){
            throw  new ServiceException("无效的username");
        }
        HashMap<String, Object> rehashMap = new HashMap<>();
        QueryWrapper<VEmp> qw = new QueryWrapper<>();
        qw.eq("employeeid",employeeid);
        //获取合作方信息
        VEmp vemp = vEmpMapper.selectOne(qw);


        rehashMap.put("employee",vemp);
        //获取人员信息
        String getempinfo = commFuncService.getempinfo(vemp.getEmployeeid(), type);
        rehashMap.put("jiesuanyuan",getempinfo);
        return rehashMap;
    }

    @Override
    public IPage<HrDepartmentx> getdept(HrDepartmentx bo, PageQuery pageQuery) {

        LambdaQueryWrapper<HrDepartmentx> hrDepartmentxLambdaQueryWrapper = Wrappers.lambdaQuery(HrDepartmentx.class);
        hrDepartmentxLambdaQueryWrapper.eq(ObjectUtil.isNotEmpty(bo.getDeptid()) , HrDepartmentx::getDeptid, bo.getDeptid());
        hrDepartmentxLambdaQueryWrapper.like(ObjectUtil.isNotEmpty(bo.getDeptname()) , HrDepartmentx::getDeptname, bo.getDeptname());
        hrDepartmentxLambdaQueryWrapper.like(ObjectUtil.isNotEmpty(bo.getDeptno()) , HrDepartmentx::getDeptno, bo.getDeptno());

        IPage<HrDepartmentx> data = Db.page(pageQuery.build(),hrDepartmentxLambdaQueryWrapper);
        CommTools.clearStrBlank(data.getRecords());
        return data;
    }

    /**
     * 查询人员信息
     * @param bo
     * @param pageQuery
     * @param empFlag  0 显示客户 1 显示所有
     * @return
     */
    @Override
    public Page<VEmp> queryVEmpPageList(VEmp bo, PageQuery pageQuery, Integer empFlag) {
        LambdaQueryWrapper<VEmp> law = Wrappers.lambdaQuery();

        law.eq(bo.getEmployeeid() != null, VEmp::getEmployeeid, bo.getEmployeeid());
        law.like(StrUtil.isNotBlank(bo.getEmployeename()), VEmp::getEmployeename, bo.getEmployeename());
        law.like(StrUtil.isNotBlank(bo.getEmployeeno()), VEmp::getEmployeeno, bo.getEmployeeno());
        if(ObjectUtil.equals(empFlag, 0)){
            law.ne(VEmp::getEmployeetypeid,20);
        }


        law.and(StringUtils.isNotBlank(bo.getKeyword()), wrapper -> {
            wrapper.like(VEmp::getEmployeename, bo.getKeyword())
                .or()
                .like(VEmp::getEmployeeno, bo.getKeyword());
        });

        Page<VEmp> res = vEmpMapper.selectPage(pageQuery.build(),law);
        CommTools.clearStrBlank(res.getRecords());
        return res;
    }

    @Override
    public TableDataInfo<IeTable3xVo> getSensitiveMatters(IeTable3xBo bo, PageQuery pageQuery) {
        bo.setRefObj("ColForExc");
        return queryPageList(bo, pageQuery);
    }



}
