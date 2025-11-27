package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.system.domain.bo.IeInvoicemBo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HrWorkexperienceBo;
import org.dromara.system.domain.vo.HrWorkexperienceVo;
import org.dromara.system.domain.HrWorkexperience;
import org.dromara.system.mapper.HrWorkexperienceMapper;
import org.dromara.system.service.IHrWorkexperienceService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 合作方资料Service业务层处理
 *
 * @author Xsx
 * @date 2025-06-17
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HrWorkexperienceServiceImpl extends ServiceImpl<HrWorkexperienceMapper, HrWorkexperience> implements IHrWorkexperienceService {

    private final HrWorkexperienceMapper baseMapper;

    /**
     * 查询合作方资料
     *
     * @param WorkExperienceID 主键
     * @return 合作方资料
     */
    @Override
    public HrWorkexperienceVo queryById(Long WorkExperienceID){
        return baseMapper.selectVoById(WorkExperienceID);
    }

    /**
     * 分页查询合作方资料列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 合作方资料分页列表
     */
    @Override
    public TableDataInfo<HrWorkexperienceVo> queryPageList(HrWorkexperienceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HrWorkexperience> lqw = buildQueryWrapper(bo);
        Page<HrWorkexperienceVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HrWorkexperienceVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的合作方资料列表
     *
     * @param bo 查询条件
     * @return 合作方资料列表
     */
    @Override
    public List<HrWorkexperienceVo> queryList(HrWorkexperienceBo bo) {
        LambdaQueryWrapper<HrWorkexperience> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoListParse(lqw);
    }

    private LambdaQueryWrapper<HrWorkexperience> buildQueryWrapper(HrWorkexperienceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HrWorkexperience> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getWorkExperienceID() != null, HrWorkexperience::getWorkExperienceID, bo.getWorkExperienceID());
        lqw.eq(bo.getEmployeeID() != null, HrWorkexperience::getEmployeeID, bo.getEmployeeID());
        lqw.eq(bo.getStartDate() != null, HrWorkexperience::getStartDate, bo.getStartDate());
        lqw.eq(bo.getEndDate() != null, HrWorkexperience::getEndDate, bo.getEndDate());
        lqw.like(StringUtils.isNotBlank(bo.getWorkUnitName()), HrWorkexperience::getWorkUnitName, bo.getWorkUnitName());
        lqw.eq(bo.getBusinessTypeID() != null, HrWorkexperience::getBusinessTypeID, bo.getBusinessTypeID());
        lqw.eq(StringUtils.isNotBlank(bo.getJobTitleID()), HrWorkexperience::getJobTitleID, bo.getJobTitleID());
        lqw.eq(StringUtils.isNotBlank(bo.getJobDutyID()), HrWorkexperience::getJobDutyID, bo.getJobDutyID());
        lqw.eq(StringUtils.isNotBlank(bo.getSuperior()), HrWorkexperience::getSuperior, bo.getSuperior());
        return lqw;
    }

    /**
     * 新增合作方资料
     *
     * @param bo 合作方资料
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HrWorkexperienceBo bo) {
        HrWorkexperience add = MapstructUtils.convert(bo, HrWorkexperience.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setWorkExperienceID(add.getWorkExperienceID());
        }
        return flag;
    }

    /**
     * 修改合作方资料
     *
     * @param bo 合作方资料
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HrWorkexperienceBo bo) {
        HrWorkexperience update = MapstructUtils.convert(bo, HrWorkexperience.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HrWorkexperience entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除合作方资料信息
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

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HrWorkexperienceBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HrWorkexperienceBo> HrWorkexperienceBos) {
        List<HrWorkexperience> HrWorkexperiences = BeanUtil.copyToList(HrWorkexperienceBos, HrWorkexperience.class);
//        return this.saveBatch(HrWorkexperiences);
        return baseMapper.saveBatchCom(HrWorkexperiences);
    }

    /**
     * 编辑合作方资料
     * @param param
     */
    public void edit(JSONObject param) {
        //获取数组
        JSONArray jsonArray = param.getJSONObject("hrwork").getJSONArray("updateRecords");
        List<HrWorkexperience> workExperienceList = BeanUtil.copyToList(jsonArray, HrWorkexperience.class);
        if (ObjectUtil.isNotEmpty(workExperienceList)) {
            // 更新
            this.updateBatchById(workExperienceList);
        }
        IaEmployeexBo employeexBo = BeanUtil.toBean(param.get("employeex"), IaEmployeexBo.class);
        //新增数组
        JSONArray insertRecords = param.getJSONObject("hrwork").getJSONArray("insertRecords");
        if (CollUtil.isNotEmpty(insertRecords)) {
            List<HrWorkexperienceBo> bos_insert = BeanUtil.copyToList(insertRecords, HrWorkexperienceBo.class);
            CollUtil.map(bos_insert, obj -> {
                obj.setEmployeeID(employeexBo.getEmployeeID());
                return obj;
            }, false);
            this.insertBatch(bos_insert);
        }

        //删除
        JSONArray removeRecords = param.getJSONObject("hrwork").getJSONArray("removeRecords");
        if (CollUtil.isNotEmpty(removeRecords)) {
            List<HrWorkexperienceBo> bos_del = BeanUtil.copyToList(removeRecords, HrWorkexperienceBo.class);
            List<Long> boisd_del = CollUtil.getFieldValues(bos_del, "WorkExperienceID",Long.class);
            this.removeBatchByIds(boisd_del);
        }

    }
    @Override
    public void deleteByempIds(List<Long> EmployeeIDs) {
        LambdaQueryWrapper<HrWorkexperience> hrWorkexperienceLambdaQueryWrapper = Wrappers.lambdaQuery(HrWorkexperience.class);
        hrWorkexperienceLambdaQueryWrapper.in(HrWorkexperience::getEmployeeID, EmployeeIDs);
        List<HrWorkexperience> list = Db.list(hrWorkexperienceLambdaQueryWrapper);
        //获取所有的主键
        List<Long> workExperienceIDs = CollUtil.getFieldValues(list, "WorkExperienceID",Long.class);

        this.deleteWithValidByIds(workExperienceIDs,false);
    }
}
