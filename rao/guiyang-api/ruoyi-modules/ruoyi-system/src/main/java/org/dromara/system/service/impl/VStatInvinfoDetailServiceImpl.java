package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.VStatInvinfo;
import org.dromara.system.domain.vo.VStatInvinfoVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.VStatInvinfoDetailBo;
import org.dromara.system.domain.vo.VStatInvinfoDetailVo;
import org.dromara.system.domain.VStatInvinfoDetail;
import org.dromara.system.mapper.VStatInvinfoDetailMapper;
import org.dromara.system.service.IVStatInvinfoDetailService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 报表出口单证明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-30
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class VStatInvinfoDetailServiceImpl extends ServiceImpl<VStatInvinfoDetailMapper, VStatInvinfoDetail> implements IVStatInvinfoDetailService {

    private final VStatInvinfoDetailMapper baseMapper;

    /**
     * 查询报表出口单证明细
     *
     * @param id 主键
     * @return 报表出口单证明细
     */
    @Override
    public VStatInvinfoDetailVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询报表出口单证明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报表出口单证明细分页列表
     */
    @Override
    public TableDataInfo<VStatInvinfoDetailVo> queryPageList(VStatInvinfoDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<VStatInvinfoDetail> lqw = buildQueryWrapper(bo);
        Page<VStatInvinfoDetailVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<VStatInvinfoDetailVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的报表出口单证明细列表
     *
     * @param bo 查询条件
     * @return 报表出口单证明细列表
     */
    @Override
    public List<VStatInvinfoDetailVo> queryList(VStatInvinfoDetailBo bo) {
        LambdaQueryWrapper<VStatInvinfoDetail> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<VStatInvinfoDetail> buildQueryWrapper(VStatInvinfoDetailBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VStatInvinfoDetail> lqw = Wrappers.lambdaQuery();
        lqw.between(params.get("beginQyrq") != null && params.get("endQyrq") != null,
            VStatInvinfoDetail::getQyrq, params.get("beginQyrq"), StrUtil.format("{} 23:59:59",params.get("endQyrq")));
        lqw.like(bo.getInvoiceno() != null, VStatInvinfoDetail::getInvoiceno, bo.getInvoiceno());
        lqw.like(bo.getConamejc() != null, VStatInvinfoDetail::getConamejc, bo.getConamejc());
        lqw.like(bo.getConfirmno() != null, VStatInvinfoDetail::getConfirmno, bo.getConfirmno());
        lqw.like(bo.getConame() != null, VStatInvinfoDetail::getConame, bo.getConame());
        lqw.like(bo.getCountrynamee() != null, VStatInvinfoDetail::getCountrynamee, bo.getCountrynamee());
        lqw.like(bo.getPdtcodec() != null, VStatInvinfoDetail::getPdtcodec, bo.getPdtcodec());
        lqw.like(bo.getPdtname() != null, VStatInvinfoDetail::getPdtname, bo.getPdtname());
        lqw.like(bo.getRefno3() != null, VStatInvinfoDetail::getRefno3, bo.getRefno3());
        lqw.like(bo.getDlvterm() != null, VStatInvinfoDetail::getDlvterm, bo.getDlvterm());
        lqw.like(bo.getPortshiping() != null, VStatInvinfoDetail::getPortshiping, bo.getPortshiping());
        lqw.like(bo.getPortdesignation() != null, VStatInvinfoDetail::getPortdesignation, bo.getPortdesignation());
        lqw.eq(bo.getCurrencycode() != null, VStatInvinfoDetail::getCurrencycode, bo.getCurrencycode());
        lqw.between(params.get("beginQuatity") != null && params.get("endQuatity") != null,
            VStatInvinfoDetail::getQuatity, params.get("beginQuatity"), params.get("endQuatity"));
        lqw.between(params.get("beginUnitprice") != null && params.get("endUnitprice") != null,
            VStatInvinfoDetail::getUnitprice, params.get("beginUnitprice"), params.get("endUnitprice"));
        lqw.between(params.get("beginNetweighsum") != null && params.get("endbeginNetweighsum") != null,
            VStatInvinfoDetail::getNetweighsum, params.get("beginNetweighsum"), params.get("endbeginNetweighsum"));
        lqw.between(params.get("beginUnitpricenetweigh") != null && params.get("endUnitpricenetweigh") != null,
            VStatInvinfoDetail::getUnitpricenetweigh, params.get("beginUnitpricenetweigh"), params.get("endUnitpricenetweigh"));
        lqw.between(params.get("beginSubprice") != null && params.get("endSubprice") != null,
            VStatInvinfoDetail::getSubprice, params.get("beginSubprice"), params.get("endSubprice"));
        lqw.between(params.get("beginSubpricea") != null && params.get("endSubpricea") != null,
            VStatInvinfoDetail::getSubpricea, params.get("beginSubpricea"), params.get("endSubpricea"));
        lqw.between(params.get("beginShippfee") != null && params.get("endShippfee") != null,
            VStatInvinfoDetail::getShippfee, params.get("beginShippfee"), params.get("endShippfee"));
        lqw.between(params.get("beginEstiminsurfee") != null && params.get("endEstiminsurfee") != null,
            VStatInvinfoDetail::getEstiminsurfee, params.get("beginEstiminsurfee"), params.get("endEstiminsurfee"));
        lqw.between(params.get("beginFob") != null && params.get("endFob") != null,
            VStatInvinfoDetail::getFob, params.get("beginFob"), params.get("endFob"));
        lqw.between(params.get("beginAmountTax") != null && params.get("endAmountTax") != null,
            VStatInvinfoDetail::getAmountTax, params.get("beginAmountTax"), params.get("endAmountTax"));
        lqw.between(params.get("beginDtra") != null && params.get("endDtra") != null,
            VStatInvinfoDetail::getDtra, params.get("beginDtra"), params.get("endDtra"));
        lqw.between(params.get("beginExchrate") != null && params.get("endExchrate") != null,
            VStatInvinfoDetail::getExchrate, params.get("beginExchrate"), params.get("endExchrate"));
        lqw.between(params.get("beginLatshipdate") != null && params.get("endLatshipdate") != null,
            VStatInvinfoDetail::getLatshipdate, params.get("beginLatshipdate"), StrUtil.format("{} 23:59:59",params.get("endLatshipdate")));
        lqw.between(params.get("beginExportDate") != null && params.get("endExportDate") != null,
            VStatInvinfoDetail::getExportDate, params.get("beginExportDate"), StrUtil.format("{} 23:59:59",params.get("endExportDate")));
        lqw.like(bo.getReferenceNo() != null, VStatInvinfoDetail::getReferenceNo, bo.getReferenceNo());
        lqw.between(params.get("beginExportdate") != null && params.get("endExportdate") != null,
            VStatInvinfoDetail::getExportDate, params.get("beginExportdate"), StrUtil.format("{} 23:59:59",params.get("endExportdate")));
        lqw.eq(bo.getDeptid() != null, VStatInvinfoDetail::getDeptid, bo.getDeptid());
        lqw.eq(bo.getEmployeeid() != null, VStatInvinfoDetail::getEmployeeid, bo.getEmployeeid());
        lqw.eq(bo.getEmpid() != null, VStatInvinfoDetail::getEmpid, bo.getEmpid());
        lqw.eq(bo.getEmployeenameJs() != null, VStatInvinfoDetail::getEmployeenameJs, bo.getEmployeenameJs());
        return lqw;
    }

    /**
     * 新增报表出口单证明细
     *
     * @param bo 报表出口单证明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(VStatInvinfoDetailBo bo) {
        VStatInvinfoDetail add = MapstructUtils.convert(bo, VStatInvinfoDetail.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
//            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改报表出口单证明细
     *
     * @param bo 报表出口单证明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(VStatInvinfoDetailBo bo) {
        VStatInvinfoDetail update = MapstructUtils.convert(bo, VStatInvinfoDetail.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(VStatInvinfoDetail entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除报表出口单证明细信息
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
     * @param VStatInvinfoDetailBos
     * @return
    */
    @Override
    public boolean insertBatch(List<VStatInvinfoDetailBo> VStatInvinfoDetailBos) {
        List<VStatInvinfoDetail> VStatInvinfoDetails = BeanUtil.copyToList(VStatInvinfoDetailBos, VStatInvinfoDetail.class);
        return baseMapper.saveBatchCom(VStatInvinfoDetails);
    }

    /**
     * 报关 -- 出口单证明细表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<VStatInvinfoDetailVo> queryPageDetailList(VStatInvinfoDetailBo bo, PageQuery pageQuery) {
        Long employeeid = LoginHelper.getLoginUser().getEmployeeid();
        String sd01 = StrUtil.format("exists(select  * from hr_employeex emp where emp.employeeid = v_stat_invinfodetail.employeeid and emp.employeetypeid in (20) and (strength = {} or jobdutyid = {} or exists(select 1 from pub_datashares share   where share.objectno = 'VD06' and share.sharingmanid = {} and (share.deptflag = '2' or share.deptflag = '1' and share.deptid = emp.deptid  or share.deptflag = '0' and exists(select 1 from pub_datasharegrpm member  where share.sharegrpid = member.sharegrpid   and (member.sharedmanid = emp.strength or member.sharedmanid = emp.jobdutyid))))))",employeeid,employeeid,employeeid);

        LambdaQueryWrapper<VStatInvinfoDetail> lqw = buildQueryWrapper(bo);
        Map<String, Object> params = bo.getParams();
        String whereOr = "";

        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            whereOr = sd01;
        } else {
            //没有查询条件  一般情况下

            whereOr = StrUtil.format("EXTRACT(DAY FROM AGE(CURRENT_DATE, qyrq)) < 105 AND {}",  sd01);
        }


        Page<VStatInvinfoDetailVo> result = baseMapper.queryPageDetailList(pageQuery.build(),whereOr, lqw);
        List<VStatInvinfoDetailVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }
}
