package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.google.common.collect.Lists;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.bo.IeSettlementsBo;
import org.dromara.system.domain.vo.IeForwardsetsVo;
import org.dromara.system.domain.vo.IeSettlementsCheckVo;
import org.dromara.system.domain.vo.IeSettlementsLingyongExportVO;
import org.dromara.system.domain.vo.IeSettlementsVo;
import org.dromara.system.enums.AuditStatusEnum;
import org.dromara.system.mapper.IeSettlementdMapper;
import org.dromara.system.mapper.IeSettlementsMapper;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * 收汇水单Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-16
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeSettlementsServiceImpl extends ServiceImpl<IeSettlementsMapper, IeSettlements> implements IIeSettlementsService {

    private final IeSettlementsMapper baseMapper;
    private final IIeSettlementmService ieSettlementmService;
    private final VEmpService vEmpService;
    private final CommFuncServiceImpl commFuncService;
    // private final IIeFilesuploadService ieFilesuploadService;
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final IIeContactBlacklistService ieContactBlacklistService;
    private final IAcctExchangerateService acctExchangerateService;
    private final IeDocFilesService ieDocFilesService;
    private final IIeForwardsetsService ieForwardsetsService;
    private final IIePaymentsService iePaymentsService;
    private final IeSettlementdMapper ieSettlementdMapper;
    private final IIeJiesuanSService ieJiesuanSService;
    private final IIeJesuanSetService ieJesuanSetService;

    /**
     * 查询收汇水单
     *
     * @param pkid 主键
     * @return 收汇水单
     */
    @Override
    public IeSettlementsVo queryById(Long pkid) {
        IeSettlementsVo vo = baseMapper.selectVoById(pkid);
        fillDetailsVO(vo);
        return vo;
    }

    @Override
    public String getNextNo() {
        return (String) commFuncService.getNextObjno("SU01", "");
    }

    /**
     * 分页查询收汇水单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 收汇水单分页列表
     */
    @Override
    public TableDataInfo<IeSettlementsVo> queryPageList(IeSettlementsBo bo, PageQuery pageQuery) {
        String objectno = "SU01";
        String sd01 = commFuncService.getDatashareSyntax(objectno, LoginHelper.getUserId().intValue(), "ie_settlements.employeeid", "ie_settlements.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        String fields = "t.*, e1.employeename as AuditManName, e2.EmployeeNo as empno, e2.employeename as empname";
        String whereOr;
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeSettlements> lqw = buildQueryWrapper(bo);

        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
            // 如果有查询条件
            whereOr = StrUtil.replace(sd01, "ie_settlements", "t");
        } else {
            // 没有查询条件  一般情况下
            whereOr = StrUtil.replace(StrUtil.format("{} AND {}", StrUtil.trim(iniQuerySyntax1), sd01), "ie_settlements", "t");
        }
        Page<IeSettlementsVo> result = baseMapper.queryPageList(fields, pageQuery.build(), lqw, whereOr);
        List<IeSettlementsVo> listre = result.getRecords();
        for (IeSettlementsVo vo : listre) {
            fillListVO(vo);
        }


        TableDataInfo<IeSettlementsVo> resinfo = TableDataInfo.build(result);

        //获取页尾总合计
        IeSettlementsVo footerdata = baseMapper.getFooterTotal(lqw, whereOr);
        resinfo.setFooter(footerdata);
        return resinfo;
    }

    @Override
    public TableDataInfo<IeSettlementsVo> queryPageListForLingyong(IeSettlementsBo bo, PageQuery pageQuery) {
        pageQuery.setOrderByColumn("settlementdate");
        pageQuery.setIsAsc("desc");
        String fields = "*";
        LambdaQueryWrapper<IeSettlements> lqw = buildQueryWrapper(bo);

        if (StrUtil.isNotBlank(lqw.getSqlSegment()) ) {
//            如果有查询条件

        } else {
            //没有查询条件  一般情况下
            lqw.apply(" t.flag3 = 0 ");

        }

//        lqw.ne(IeSettlements::getControl2, 1);
        Page<IeSettlementsVo> result = baseMapper.queryPageListForLingyong(fields, pageQuery.build(), lqw, null);
        List<IeSettlementsVo> listre = result.getRecords();
        for (IeSettlementsVo vo : listre) {
            fillListVO(vo);
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的收汇水单列表
     *
     * @param bo 查询条件
     * @return 收汇水单列表
     */
    @Override
    public List<IeSettlementsVo> queryList(IeSettlementsBo bo) {
        String objectno = "SU01";
        String sd01 = commFuncService.getDatashareSyntax(objectno, LoginHelper.getUserId().intValue(), "ie_settlements.employeeid", "ie_settlements.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        String fields = "t.*, e1.employeename as AuditManName, e2.EmployeeNo as empno, e2.employeename as empname";
        String whereOr;
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeSettlements> lqw = buildQueryWrapper(bo);

        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
            // 如果有查询条件
            whereOr = StrUtil.replace(sd01, "ie_settlements", "t");
        } else {
            // 没有查询条件  一般情况下
            whereOr = StrUtil.replace(StrUtil.format("{} AND {}", StrUtil.trim(iniQuerySyntax1), sd01), "ie_settlements", "t");
        }
        List<IeSettlementsVo> list = baseMapper.queryPageList(fields, lqw, whereOr);
        for (IeSettlementsVo ieSettlementsVo : list) {
            fillListVO(ieSettlementsVo);
        }
        return list;
    }

    private LambdaQueryWrapper<IeSettlements> buildQueryWrapper(IeSettlementsBo bo) {
        Map<String, Object> params = bo.getParams();
        QueryWrapper<IeSettlements> queryWrapper = Wrappers.query();
        queryWrapper.eq(Objects.nonNull(bo.getIsAudit()), "isnull(t.isAudit, 0)", bo.getIsAudit())
            .eq(Objects.nonNull(bo.getControl3()), "isnull(t.control3,0)", bo.getControl3())
            .eq(Objects.nonNull(bo.getControl1()), "isnull(t.control1,0)", bo.getControl1())
            .eq(Objects.nonNull(bo.getFlag4()), "isnull(t.flag4,0)", bo.getFlag4());
        LambdaQueryWrapper<IeSettlements> lqw = queryWrapper.lambda();
        lqw.eq(StringUtils.isNotEmpty(bo.getSettlementno()), IeSettlements::getSettlementno, bo.getSettlementno());
        lqw.eq(Objects.nonNull(bo.getAuditMan()), IeSettlements::getAuditMan, bo.getAuditMan());
        lqw.exists("1".equals(bo.getFlagChar()), "select 1 from ie_settlementd where t.pkid = ie_settlementd.fpkid and isnull(ie_settlementd.flagchar,'N') = 'Y'");
        lqw.exists("2".equals(bo.getFlagChar()), "select 1 from ie_settlementd where t.pkid = ie_settlementd.fpkid and isnull(ie_settlementd.flagchar,'N') = 'N'");
        lqw.exists("3".equals(bo.getFlagChar()), "select 1 from ie_settlementm where t.pkid = ie_settlementm.fpkid");
        lqw.notExists("4".equals(bo.getFlagChar()), "select 1 from ie_settlementm where t.pkid = ie_settlementm.fpkid");
        lqw.ge(Objects.nonNull(bo.getSettlementmoneyStart()), IeSettlements::getSettlementmoney, bo.getSettlementmoneyStart());
        lqw.le(Objects.nonNull(bo.getSettlementmoneyEnd()), IeSettlements::getSettlementmoney, bo.getSettlementmoneyEnd());
        lqw.eq(Objects.nonNull(bo.getFlag3()), IeSettlements::getFlag3, bo.getFlag3());
        lqw.exists(StringUtils.isNotEmpty(bo.getInvoiceno()), StrUtil.format("select 1 from IE_SettlementM a where a.Fpkid = t.pkid and a.invoiceno like '%{}%' ", bo.getInvoiceno()));
        lqw.eq(StringUtils.isNotEmpty(bo.getSettlementbank()), IeSettlements::getSettlementbank, bo.getSettlementbank());
        lqw.exists("1".equals(bo.getControl10()), StrUtil.format("select 1 from v_settle_emp where t.pkid = v_settle_emp.fpkid and v_settle_emp.emp_cnt > 1"));
        lqw.exists("2".equals(bo.getControl10()), StrUtil.format("select 1 from v_settle_emp where t.pkid = v_settle_emp.fpkid and v_settle_emp.emp_cnt = 1"));
        lqw.ge(Objects.nonNull(bo.getTotalmoneyStart()), IeSettlements::getTotalmoney, bo.getTotalmoneyStart());
        lqw.le(Objects.nonNull(bo.getTotalmoneyEnd()), IeSettlements::getTotalmoney, bo.getTotalmoneyEnd());
        if (Objects.nonNull(bo.getPingzh())) {
            if (bo.getPingzh() == 1) {
                lqw.exists("select 1 from v_settle_js where t.pkid = v_settle_js.pkid and v_settle_js.jsflag = 'Y'");
            } else if (bo.getPingzh() == 2) {
                lqw.exists("select 1 from v_settle_js where t.pkid = v_settle_js.pkid and v_settle_js.jsflag = 'P'");
            } else if (bo.getPingzh() == 3) {
                lqw.exists("select 1 from v_settle_js where t.pkid = v_settle_js.pkid and v_settle_js.jsflag = 'N'");
            }
        }
        lqw.ge(Objects.nonNull(bo.getEnteraccountmoneyStart()), IeSettlements::getEnteraccountmoney, bo.getEnteraccountmoneyStart());
        lqw.le(Objects.nonNull(bo.getEnteraccountmoneyEnd()), IeSettlements::getEnteraccountmoney, bo.getEnteraccountmoneyEnd());
        lqw.exists(Objects.nonNull(bo.getTeamId()), StrUtil.format("select 1 from ie_settlementd where t.pkid = ie_settlementd.fpkid and ie_settlementd.teamid = {}", bo.getTeamId()));
        lqw.like(StringUtils.isNotEmpty(bo.getConamejc()), IeSettlements::getConamejc, bo.getConamejc());
        lqw.exists("1".equals(bo.getPingzz()), "select 1 from v_settle_ly where t.pkid = v_settle_ly.pkid and v_settle_ly.ly_flag = 'N'");
        lqw.exists("2".equals(bo.getPingzz()), "select 1 from v_settle_ly where t.pkid = v_settle_ly.pkid and v_settle_ly.ly_flag = 'Y'");
        lqw.eq(Objects.nonNull(bo.getFlag2()), IeSettlements::getFlag2, bo.getFlag2());
        lqw.exists(Objects.nonNull(bo.getLingyongyewuyuanId()), StrUtil.format("select 1 from ie_settlementd where t.pkid = ie_settlementd.fpkid and ie_settlementd.employeeid = {}", bo.getLingyongyewuyuanId()));
        lqw.exists(Objects.nonNull(bo.getLingyongInputerId()), StrUtil.format("select 1 from ie_settlementd where t.pkid = ie_settlementd.fpkid and ie_settlementd.empid = {}", bo.getLingyongInputerId()));
        lqw.exists(Objects.nonNull(bo.getFapiaoyewuyuanId()), StrUtil.format("select 1 from IE_Settlementm where t.pkid = IE_Settlementm.fpkid and ltrim(rtrim(isnull(ie_settlementm.invoiceno,''))) <> '' and ie_settlementm.empid = {}", bo.getFapiaoyewuyuanId()));
        lqw.exists(Objects.nonNull(bo.getFapiaobumenId()), StrUtil.format("select 1 from IE_Settlementm where t.pkid = IE_Settlementm.fpkid and ie_settlementm.deptid = {}", bo.getFapiaobumenId()));
        lqw.eq(Objects.nonNull(bo.getFlag1()), IeSettlements::getFlag1, bo.getFlag1());
        lqw.eq(StringUtils.isNotEmpty(bo.getCountrycode()), IeSettlements::getCountrycode, bo.getCountrycode());
        lqw.eq(StringUtils.isNotEmpty(bo.getCurrencycode()), IeSettlements::getCurrencycode, bo.getCurrencycode());
        lqw.like(StringUtils.isNotEmpty(bo.getCmpid()), IeSettlements::getCmpid, bo.getCmpid());
        lqw.eq(StringUtils.isNotEmpty(bo.getRectype()), IeSettlements::getRectype, bo.getRectype());
        lqw.like(StringUtils.isNotEmpty(bo.getSummary()), IeSettlements::getSummary, bo.getSummary());
        lqw.eq(Objects.nonNull(bo.getInputerId()), IeSettlements::getEmpid, bo.getInputerId());
        lqw.eq(Objects.nonNull(bo.getInputDeptId()), IeSettlements::getDeptid, bo.getInputDeptId());
        lqw.exists(Objects.nonNull(bo.getConfirmerId()), StrUtil.format("select 1 from ie_settlementd where t.pkid = ie_settlementd.fpkid and ie_settlementd.empid1 = {}", bo.getConfirmerId()));
        if (ArrayUtil.isNotEmpty(bo.getSettlementdateArr())) {
            lqw.between(IeSettlements::getSettlementdate, StrUtil.format("{} 00:00:00",bo.getSettlementdateArr()[0]), StrUtil.format("{} 23:59:59",bo.getSettlementdateArr()[1]));
        }
        if (ArrayUtil.isNotEmpty(bo.getAuditDateArr())) {
            lqw.between(IeSettlements::getAuditDate, bo.getAuditDateArr()[0], bo.getAuditDateArr()[1]);
        }
        if (ArrayUtil.isNotEmpty(bo.getConfirmDateArr())) {
            lqw.exists(StrUtil.format("select 1 from ie_settlementD where t.pkid = ie_settlementD.fpkid and (ie_settlementD.ConfDate between '{}' and '{} 23:59:59') ", bo.getConfirmDateArr()[0], bo.getConfirmDateArr()[1]));
        }
        if (ArrayUtil.isNotEmpty(bo.getExchangedateArr())) {
            lqw.between(IeSettlements::getExchangedate, bo.getExchangedateArr()[0], bo.getExchangedateArr()[1] + " 23:59:59");
        }
        if (ArrayUtil.isNotEmpty(bo.getInputdateArr())) {
            lqw.between(IeSettlements::getInputdate, bo.getInputdateArr()[0], bo.getInputdateArr()[1] + " 23:59:59");
        }
        return lqw;
    }

    /**
     * 新增收汇水单
     *
     * @return 是否新增成功
     */
    @Override
    public IeSettlements insertByBo(JSONObject param) {
        IeSettlements add = param.getJSONObject("settlements").to(IeSettlements.class);
        validEntityBeforeSave(add);
        fillData(add, true);
        add.setControl2(0L);
        add.setGroupid(0L);
        add.setIsAudit(0L);
        if (LoginHelper.isSuperAdmin()) {
            add.setEmpid(1988L);
            add.setDeptid(191L);
        }
        add.setNegotiatingdays(1L);
        add.setNegotiatingrate(BigDecimal.ONE);
        add.setNegotiatinginterest(BigDecimal.ZERO);
        add.setExchangerate(Objects.isNull(add.getExchangerate()) ? BigDecimal.ONE : add.getExchangerate());
        add.setExchangeratestat(Objects.isNull(add.getExchangeratestat()) ? BigDecimal.ONE : add.getExchangeratestat());
        add.setInputdate(new Date());
        baseMapper.insert(add);

        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(add.getPkid());
                obj.setObjectno("SU01");
                obj.setObjno(add.getSettlementno());
                return obj;
            }, false);
            ieFilesuploadService.addall(ieFilesuploads);

            updateControl3(add.getPkid());
        }
        return add;
    }

    /**
     * 修改收汇水单
     *
     * @return 是否修改成功
     */
    @Override
    public IeSettlementsVo updateByBo(JSONObject param) {
        IeSettlements update = param.getJSONObject("settlements").to(IeSettlements.class);
        update.setFlag3(null);
        validEntityBeforeUpdate(update);
        if (update.getIsAudit() == 1) {
            update(
                Wrappers.lambdaUpdate(IeSettlements.class)
                    .set(IeSettlements::getSummary, update.getSummary())
                    .eq(IeSettlements::getPkid, update.getPkid())
            );
            return null;
        }
        fillData(update, false);
        //  处理附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(update.getPkid());
                obj.setObjectno("SU01");
                obj.setObjno(update.getSettlementno());
                return obj;
            }, false);
            ieFilesuploadService.addall(ieFilesuploads);
        }
        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }
        baseMapper.updateById(update);
        updateControl3(update.getPkid());
        return queryById(update.getPkid());
    }

    @Override
    public void updateRate(IeSettlements settlements) {
        update(
            Wrappers.lambdaUpdate(IeSettlements.class)
                .set(IeSettlements::getExchangerate, settlements.getExchangerate())
                .set(IeSettlements::getExchangeratestat, settlements.getExchangeratestat())
                .set(IeSettlements::getEnteraccountmoney, settlements.getEnteraccountmoney())
                .set(IeSettlements::getFlag2, 1)
                .set(IeSettlements::getExchangedate, settlements.getExchangedate())
                .eq(IeSettlements::getPkid, settlements.getPkid())
        );
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeSettlements entity) throws ServiceException {
        long count = count(
            Wrappers.lambdaQuery(IeSettlements.class)
                .eq(IeSettlements::getSettlementno, entity.getSettlementno())
        );
        if (count > 0) {
            throw new ServiceException("收汇水单的单号已存在");
        }
        commonValidEntity(entity);
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeUpdate(IeSettlements entity) throws ServiceException {
        IeSettlements dbOne = getById(entity.getPkid());
        if (dbOne == null) {
            throw new ServiceException("收汇水单不存在");
        }
        long count = iePaymentsService.count(
            new QueryWrapper<IePayments>()
                .eq("isnull(setid,0)", dbOne.getPkid())
        );
        if (count > 0) {
            throw new ServiceException(StrUtil.format("水单({})已生成付款单,暂时无法修改!", dbOne.getSettlementno()));
        }
        List<String> invoiceNoList = new ArrayList<>();
        List<IeSettlementd> settlementdList = ieSettlementdMapper.selectList(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, dbOne.getPkid())
        );
        if (CollectionUtils.isNotEmpty(settlementdList)) {
            List<String> tempList = settlementdList.stream()
                .map(IeSettlementd::getInvoiceno)
                .filter(StringUtils::isNotEmpty)
                .toList();
            invoiceNoList.addAll(tempList);
        }
        List<IeSettlementm> settlementmList = ieSettlementmService.list(
            Wrappers.lambdaQuery(IeSettlementm.class)
                .eq(IeSettlementm::getFpkid, dbOne.getPkid())
        );
        if (CollectionUtils.isNotEmpty(settlementmList)) {
            List<String> tempList = settlementmList.stream()
                .map(IeSettlementm::getInvoiceno)
                .filter(StringUtils::isNotEmpty)
                .toList();
            invoiceNoList.addAll(tempList);
        }
        if (CollectionUtils.isNotEmpty(invoiceNoList)) {
            count = ieJiesuanSService.count(
                Wrappers.lambdaQuery(IeJiesuanS.class)
                    .in(IeJiesuanS::getInvoiceno, invoiceNoList)
                    .notIn(
                        IeJiesuanS::getAuditstatus,
                        Lists.newArrayList(
                            "",
                            AuditStatusEnum.UN.getCode(),
                            AuditStatusEnum.D.getCode(),
                            AuditStatusEnum.UA.getCode(),
                            AuditStatusEnum.D1.getCode(),
                            AuditStatusEnum.N.getCode(),
                            AuditStatusEnum.N1.getCode()
                        )
                    )
            );
            if (count > 0) {
                throw new ServiceException("所选收汇水单中的出口发票已结算，不能修改!");
            }
        }
        commonValidEntity(entity);
    }

    private void commonValidEntity(IeSettlements entity) {
        if (Objects.nonNull(entity.getSettlementmoney()) && entity.getSettlementmoney().scale() > 2) {
            throw new ServiceException("外币入账金额最多只能输入2位小数");
        }
        if (NumberUtil.equals(BigDecimal.ZERO, entity.getExchangerate())) {
            throw new ServiceException("折RMB汇率不能为0");
        }
        if (Objects.nonNull(entity.getExchangerate()) && entity.getExchangerate().scale() > 8) {
            throw new ServiceException("折RMB汇率最多只能输入8位小数");
        }
        if (NumberUtil.equals(BigDecimal.ZERO, entity.getExchangeratestat())) {
            throw new ServiceException("折USD汇率不能为0");
        }
        if (Objects.nonNull(entity.getExchangeratestat()) && entity.getExchangeratestat().scale() > 8) {
            throw new ServiceException("折RMB汇率最多只能输入8位小数");
        }
        if (Objects.nonNull(entity.getRelamount()) && entity.getRelamount().scale() > 2) {
            throw new ServiceException("释放保证金最多只能输入2位小数");
        }
        if ("RMB".equals(entity.getCurrencycode()) && !NumberUtil.equals(BigDecimal.ONE, entity.getExchangerate())) {
            throw new ServiceException("币种为RMB时，折RMB汇率必须为1，请处理！");
        }
    }

    /**
     * 校验并批量删除收汇水单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Transactional
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            List<IeSettlements> list = listByIds(ids);
            for (IeSettlements ieSettlements : list) {
                if (ieSettlements.getIsAudit() == 1) {
                    throw new ServiceException("收汇水单已审核，不可删除");
                }
                // 水单领用表是否存在记录
                long count = ieSettlementdMapper.selectCount(
                    Wrappers.lambdaQuery(IeSettlementd.class)
                        .eq(IeSettlementd::getFpkid, ieSettlements.getPkid())
                );
                if (count > 0) {
                    throw new ServiceException("水单存在领用记录，暂时不能删除!");
                }
                // 验水单领用明细中出口发票号是否已结算
                List<String> invoiceNoList = new ArrayList<>();
                List<IeSettlementd> settlementdList = ieSettlementdMapper.selectList(
                    Wrappers.lambdaQuery(IeSettlementd.class)
                        .eq(IeSettlementd::getFpkid, ieSettlements.getPkid())
                );
                if (CollectionUtils.isNotEmpty(settlementdList)) {
                    List<String> tempList = settlementdList.stream()
                        .map(IeSettlementd::getInvoiceno)
                        .filter(StringUtils::isNotEmpty)
                        .toList();
                    invoiceNoList.addAll(tempList);
                }
                List<IeSettlementm> settlementmList = ieSettlementmService.list(
                    Wrappers.lambdaQuery(IeSettlementm.class)
                        .eq(IeSettlementm::getFpkid, ieSettlements.getPkid())
                );
                if (CollectionUtils.isNotEmpty(settlementmList)) {
                    List<String> tempList = settlementmList.stream()
                        .map(IeSettlementm::getInvoiceno)
                        .filter(StringUtils::isNotEmpty)
                        .toList();
                    invoiceNoList.addAll(tempList);
                }
                if (CollectionUtils.isNotEmpty(settlementdList)) {
                    count = ieJiesuanSService.count(
                        Wrappers.lambdaQuery(IeJiesuanS.class)
                            .in(IeJiesuanS::getInvoiceno, invoiceNoList)
                            .in(
                                IeJiesuanS::getAuditstatus,
                                Lists.newArrayList(
                                    AuditStatusEnum.Y.getCode(),
                                    AuditStatusEnum.Y1.getCode(),
                                    AuditStatusEnum.Y2.getCode()
                                )
                            )
                    );
                    if (count > 0) {
                        throw new ServiceException("所选收汇水单中的出口发票已结算，不能删除!");
                    }
                }
                // 判断水单是否关联结算单
                count = ieJesuanSetService.count(
                    Wrappers.lambdaQuery(IeJesuanSet.class)
                        .eq(IeJesuanSet::getSettlementno, ieSettlements.getSettlementno())
                );
                if (count > 0) {
                    throw new ServiceException("结算单与所选收汇水单有关联，不能删除!");
                }
                count = iePaymentsService.count(
                    new QueryWrapper<IePayments>()
                        .eq("isnull(setid,0)", ieSettlements.getPkid())
                );
                if (count > 0) {
                    throw new ServiceException(StrUtil.format("水单({})已生成付款单,暂时无法删除!", ieSettlements.getSettlementno()));
                }
                if (!Objects.equals(LoginHelper.getUserId(), ieSettlements.getEmpid())) {
                    throw new ServiceException("登录人与当前水单录入人不一致，不允许删除水单");
                }
            }
        }
        removeByIds(ids);
        return true;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeSettlementsBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeSettlementsBo> IeSettlementsBos) {
        List<IeSettlements> IeSettlementss = BeanUtil.copyToList(IeSettlementsBos, IeSettlements.class);
        return false;
    }

    @Override
    public void audit(IeSettlements settlements) {
        update(
            Wrappers.lambdaUpdate(IeSettlements.class)
                .eq(IeSettlements::getPkid, settlements.getPkid())
                .set(IeSettlements::getIsAudit, 1)
                .set(IeSettlements::getAuditMan, LoginHelper.isSuperAdmin() ? 1988L : LoginHelper.getUserId())
                .set(IeSettlements::getAuditDate, new Date())
                .set(IeSettlements::getAuditDes, settlements.getAuditDes())
        );
    }

    @Override
    public void cancelAudit(IeSettlements settlements) {
        update(
            Wrappers.lambdaUpdate(IeSettlements.class)
                .eq(IeSettlements::getPkid, settlements.getPkid())
                .set(IeSettlements::getIsAudit, 0)
                .set(IeSettlements::getAuditMan, null)
                .set(IeSettlements::getAuditDate, null)
                .set(IeSettlements::getAuditDes, null)
        );
    }

    @Override
    public VEmp getEmployeeInfo(Long empId) {
        return Objects.isNull(empId) ? getEmployee(LoginHelper.isSuperAdmin() ? 1988L : LoginHelper.getUserId()).orElse(null) : getEmployee(empId).orElse(null);
    }

    @Override
    public List<IeSettlementsCheckVo> beforeSaveCheck(JSONObject param) {
        String formMode = param.getString("formMode");
        IeSettlements entity = param.getJSONObject("settlements").to(IeSettlements.class);
        List<IeSettlementsCheckVo> checkList = new ArrayList<>();
        if ("add".equals(formMode)) {
            long count = count(
                Wrappers.lambdaQuery(IeSettlements.class)
                    .eq(IeSettlements::getCmpid, entity.getCmpid())
                    .eq(IeSettlements::getSettlementmoney, entity.getSettlementmoney())
                    .ne(Objects.nonNull(entity.getPkid()), IeSettlements::getPkid, entity.getPkid())
            );
            if (count > 0) {
                checkList.add(new IeSettlementsCheckVo("C", "已存在相同的付款公司和外币入账金额，是否确定要录入？"));
            }

            count = count(
                Wrappers.lambdaQuery(IeSettlements.class)
                    .eq(IeSettlements::getSettlementdate, entity.getSettlementdate())
                    .eq(IeSettlements::getSettlementmoney, entity.getSettlementmoney())
                    .ne(Objects.nonNull(entity.getPkid()), IeSettlements::getPkid, entity.getPkid())
            );
            if (count > 0) {
                checkList.add(new IeSettlementsCheckVo("C", "已存在相同的结汇日期和外币入账金额，是否确定要录入？"));
            }
            if (entity.getFlag2() == 1L) {
                if (isExchangeRateDeviation(entity) != null) {
                    checkList.add(new IeSettlementsCheckVo("W", "本次结汇汇率与基准汇率偏差超过0.01，请检查"));
                }
            }
            count = ieContactBlacklistService.count(
                Wrappers.lambdaQuery(IeContactBlacklist.class)
                    .eq(IeContactBlacklist::getDoctype, "WSHMD")
                    .eq(IeContactBlacklist::getFlag1, 1L)
                    .in(IeContactBlacklist::getAuditstatus, Lists.newArrayList("Y", "Y1", "Y2"))
                    .eq(IeContactBlacklist::getConame, entity.getCmpid())
            );
            if (count > 0) {
                checkList.add(new IeSettlementsCheckVo("W", StrUtil.format("\"{}\"名称已存在于外商黑名单中,请注意!", entity.getCmpid())));
            }
        }
        // 国别涉及制裁国家的，保存时给出提供“国别为被制裁国家，请核对”（制裁国家取风控基础表中的数据类型=制裁国家）
        long riskCountryCount = baseMapper.queryRiskCountryCount(entity.getCountryname());
        if (riskCountryCount > 0) {
            checkList.add(new IeSettlementsCheckVo("W", "国别为被制裁国家，请核对"));
        }
        return checkList;
    }

    @Override
    public BigDecimal calcRelamount(JSONObject param) {
        IeSettlements entity = param.getJSONObject("settlements").to(IeSettlements.class);
        BigDecimal settlementmoney = entity.getSettlementmoney(); //本次交割金额
        IeSettlements historyData = getOne(
            new QueryWrapper<>(IeSettlements.class)
                .select("sum(settlementmoney) as settlementmoney", "sum(relamount) as relamount")
                .lambda()
                .eq(IeSettlements::getDocid, entity.getDocid())
        );
        BigDecimal hisSettlementmoney = BigDecimal.ZERO;    //汇总的历史交割金额
        BigDecimal hisRelamount = BigDecimal.ZERO;  //汇总的历史释放保证金
        if (Objects.nonNull(historyData)) {
            hisSettlementmoney = historyData.getSettlementmoney();
            hisRelamount = historyData.getRelamount();
        }
        IeForwardsetsVo forwardsets = ieForwardsetsService.queryById(entity.getDocid());
        BigDecimal lockamount = forwardsets.getLockamount(); //锁汇金额
        BigDecimal marginamount = forwardsets.getMarginamount(); //远期结汇保证金
        if (NumberUtil.isLess(lockamount, NumberUtil.add(settlementmoney, hisSettlementmoney))) {   // 锁汇金额 < 本次交割金额 + 历史交割金额
            //释放保证金 = 远期结汇保证金 - 历史释放保证金
            return NumberUtil.sub(marginamount, hisRelamount);
        } else {
            if (!NumberUtil.equals(lockamount, BigDecimal.ZERO)) {  // 锁汇金额 <> 0
                //释放保证金 = 本次交割金额 / 锁汇金额 * 远期结汇保证金
                return NumberUtil.mul(
                    NumberUtil.div(settlementmoney, lockamount),
                    marginamount
                ).setScale(2, RoundingMode.HALF_UP);
            } else {
                //释放保证金 = 0
                return BigDecimal.ZERO;
            }
        }
    }

    @Override
    public void updateControl3(Long pkid) {
        List<IeDocFiles> list = ieDocFilesService.list(
            Wrappers.lambdaQuery(IeDocFiles.class)
                .eq(IeDocFiles::getObjectno, "SU01")
                .eq(IeDocFiles::getObjid, pkid)
        );
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        List<String> fileClassList = list.stream()
            .map(IeDocFiles::getFileclass)
            .peek(CommTools::clearStrBlankone)
            .toList();
        List<String> control3List = Lists.newArrayList("01", "02", "03", "04");
        control3List.removeAll(fileClassList);
        update(
            Wrappers.lambdaUpdate(IeSettlements.class)
                .set(IeSettlements::getControl3, CollectionUtils.isEmpty(control3List) ? 1L : 0L)
                .eq(IeSettlements::getPkid, pkid)
        );
    }

    @Override
    public String getJiehuiFlag(JSONObject param) {
        IeSettlements settlements = param.getJSONObject("settlements").to(IeSettlements.class);
        if (StringUtils.isEmpty(settlements.getCmpid()) && StringUtils.isEmpty(settlements.getAccountno1())) {
            return "N";
        }
        long count = ieContactBlacklistService.count(
            Wrappers.lambdaQuery(IeContactBlacklist.class)
                .eq(IeContactBlacklist::getDoctype, "Delaycus")
                .and(wrapper -> {
                    wrapper.eq(StringUtils.isNotEmpty(settlements.getCmpid()), IeContactBlacklist::getConame, settlements.getCmpid())
                        .or()
                        .eq(StringUtils.isNotEmpty(settlements.getAccountno1()), IeContactBlacklist::getConame, settlements.getAccountno1());
                })
        );
        return count > 0 && StringUtils.isEmpty(settlements.getDocno()) ? "N" : "Y";
    }

    @Override
    public BigDecimal rateCheck(IeSettlements settlements) {
        return isExchangeRateDeviation(settlements);
    }

    @Override
    public List<IeSettlementsLingyongExportVO> exportLingyong(IeSettlementsBo bo) {
        String objectno = "SU01";
        String sd01 = commFuncService.getDatashareSyntax(objectno, LoginHelper.getUserId().intValue(), "ie_settlements.employeeid", "ie_settlements.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        String whereOr;
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeSettlements> lqw = buildQueryWrapper(bo);
        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
            // 如果有查询条件
            whereOr = StrUtil.replace(sd01, "ie_settlements", "t");
        } else {
            // 没有查询条件  一般情况下
            whereOr = StrUtil.replace(StrUtil.format("{} AND {}", StrUtil.trim(iniQuerySyntax1), sd01), "ie_settlements", "t");
        }
        return baseMapper.queryForExportLingyong(lqw, whereOr);
    }

    /**
     * B端领用到合作方后没有提示，且把flag4=1，删除领用记录的时候要再置flag4=0
     * @param pkid
     */
    @Override
    public void updateFlag4(Long pkid) {
        LambdaQueryWrapper<IeSettlementd> lqw = Wrappers.lambdaQuery(IeSettlementd.class);
        lqw.eq(IeSettlementd::getFpkid, pkid);
        long count = Db.count(lqw);

        if (count > 0) {
            update(
                Wrappers.lambdaUpdate(IeSettlements.class)
                    .set(IeSettlements::getFlag4, 1L)
                    .eq(IeSettlements::getPkid, pkid)
            );
        } else {
            update(
                Wrappers.lambdaUpdate(IeSettlements.class)
                    .set(IeSettlements::getFlag4, 0L)
                    .eq(IeSettlements::getPkid, pkid)
            );
        }

    }

    /**
     * 获取员工
     * @param employeeId 员工id
     */
    private Optional<VEmp> getEmployee(Long employeeId) {
        if (Objects.isNull(employeeId)) {
            return Optional.empty();
        }
        VEmp employeex = vEmpService.getOne(
            Wrappers.lambdaQuery(VEmp.class)
                .eq(VEmp::getEmployeeid, employeeId)
        );
        return Optional.ofNullable(employeex);
    }

    /**
     * 填充列表vo
     */
    private void fillListVO(IeSettlementsVo vo) {
        vo.setTongjimoney(NumberUtil.mul(vo.getSettlementmoney(), vo.getExchangeratestat()));


        //去除字符串属性的前后空格
        CommTools.clearStrBlankone(vo);
    }

    /**
     * 填充详情vo
     */
    private void fillDetailsVO(IeSettlementsVo vo) {
        Optional<VEmp> auditManOptional = getEmployee(vo.getAuditMan());
        auditManOptional.ifPresent(employeex -> vo.setAuditManName(employeex.getEmployeename()));
        Optional<VEmp> employeexOptional = getEmployee(vo.getEmpid());
        employeexOptional.ifPresent(employeex -> {
            vo.setEmpno(employeex.getEmployeeno());
            vo.setEmpname(employeex.getEmployeename());
        });
        vo.setTongjimoney(NumberUtil.mul(vo.getSettlementmoney(), vo.getExchangeratestat()));
        //去除字符串属性的前后空格
        CommTools.clearStrBlankone(vo);
        // 如果水单被结算单引用，或者存在领用记录，水单主表水单号，则控制收汇单界面，折RMB汇率(exchangerate)，折USD汇率(exchangeratestat)，外币入账金额(settlementmoney)不能输入
        long count = baseMapper.countUseByJiesuan(vo.getSettlementno());
        if (count > 0) {
            vo.setEditFlag(false);
        }
        count = ieSettlementdMapper.selectCount(
            Wrappers.lambdaQuery(IeSettlementd.class)
                .eq(IeSettlementd::getFpkid, vo.getPkid())
        );
        if (count > 0) {
            vo.setEditFlag(false);
        }

    }

    /**
     * 保存或更新前填充数据
     */
    private void fillData(IeSettlements entity, boolean isAdd) {
        if (isAdd) {
            Long pkid = (Long) commFuncService.getNextObjid("IE_settleSID");
            entity.setPkid(pkid);
            if (ObjectUtil.isEmpty(entity.getSettlementno())) {
                entity.setSettlementno(getNextNo());
            }
        } else {
            List<String> employeeNoList = baseMapper.queryREmployeeNos(entity.getCmpid(), entity.getPkid());
            if (CollectionUtils.isEmpty(employeeNoList)) {
                entity.setFlag4(0L);
            } else {
                entity.setFlag4(1L);
            }
        }

    }

    /**
     * 汇率与基准汇率是否有偏差
     */
    private BigDecimal isExchangeRateDeviation(IeSettlements entity) {
        BigDecimal exchangeRate = baseMapper.queryExchangeRate(entity.getCurrencycode(), DateUtil.formatDate(new Date()));
        exchangeRate = exchangeRate == null ? BigDecimal.ZERO : exchangeRate;
        BigDecimal result = NumberUtil.sub(entity.getExchangerate(), exchangeRate).abs();
        if (NumberUtil.isGreater(result, new BigDecimal("0.01"))) {
            return exchangeRate;
        } else {
            return null;
        }
    }

}
