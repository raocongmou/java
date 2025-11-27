package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.VInvoicesJdBo;
import org.dromara.system.domain.excelvo.IeInvoicesExcelVo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IIeJiesuanSService;
import org.dromara.system.service.IIeTable3xService;
import org.dromara.system.service.VIeInvoicesService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author XSX
 * @description 针对表【v_ie_invoices】的数据库操作Service实现
 * @createDate 2025-01-06 21:58:43
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class VIeInvoicesServiceImpl extends ServiceImpl<VIeInvoicesMapper, VIeInvoices>
    implements VIeInvoicesService {

    private final VIeInvoicesMapper baseMapper;

    private final IeInvoicemMapper ieInvoicemMapper;


    /**
     * 分页查询出口单证制作列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证制作分页列表
     */
    @Override
    public TableDataInfo<VIeInvoicesVo> queryPageList(IeInvoicesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<VIeInvoices> lqw = buildQueryWrapper(bo);
        Page<VIeInvoicesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<VIeInvoicesVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }


    /**
     * 根据内外部用户查询出口单证制作列表
     *
     * @param bo
     * @param pageQuery
     * @return
     */

    @Override
    public TableDataInfo<VIeInvoicesVo> queryPageListBytype(IeInvoicesBo bo, PageQuery pageQuery, String type) {
//        commFuncService.getDatashareSyntax();
        return TableDataInfo.build();
    }


    private LambdaQueryWrapper<VIeInvoices> buildQueryWrapper(IeInvoicesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VIeInvoices> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotBlank(bo.getInvoiceNo())) {
            lqw.apply("v_ie_invoices.InvoiceNo = {0}", bo.getInvoiceNo());
        }
        lqw.eq(StringUtils.isNotBlank(bo.getObjectNo()), VIeInvoices::getObjectNo, bo.getObjectNo());
        lqw.between(params.get("beginInvoiceDate") != null && params.get("endInvoiceDate") != null,
            VIeInvoices::getInvoiceDate, params.get("beginInvoiceDate"), StrUtil.format("{} 23:59:59",params.get("endInvoiceDate")));

        //商品大类
        lqw.exists(ObjectUtil.isNotEmpty(bo.getInvoicemrefno3()),
            StrUtil.format("SELECT 1 FROM IE_INVOICEM WHERE IE_INVOICEM.Invoiceno=v_ie_invoices.InvoiceNo AND IE_INVOICEM.RefNo3 = '{}'", bo.getInvoicemrefno3()));
        //单证交接日期
        lqw.between(params.get("beginInvTakeOverDate") != null && params.get("endInvTakeOverDate") != null,
            VIeInvoices::getInvTakeOverDate, params.get("beginInvTakeOverDate"), params.get("endInvTakeOverDate"));
        //出口日期
        lqw.apply(params.get("beginExportDate") != null && params.get("endExportDate") != null,
            "IE_INVOICES1.ExportDate BETWEEN {0} AND {1}", params.get("beginExportDate"), params.get("endExportDate"));
        lqw.apply(ObjectUtil.isNotEmpty(params.get("ExportDateNotNull")),"IE_INVOICES1.ExportDate is not NULL");
        //交单日期
        lqw.between(params.get("beginshipdate") != null && params.get("endshipdate") != null,
            VIeInvoices::getShipdate, params.get("beginshipdate"), params.get("endshipdate"));
        //申报日期
        lqw.apply(params.get("beginsbdate") != null && params.get("endsbdate") != null,
            "IE_INVOICES1.sbdate BETWEEN {0} AND {1}", params.get("beginsbdate"), params.get("endsbdate"));

        //退单日期
        lqw.apply(params.get("begintddate") != null && params.get("endtddate") != null,
            "IE_INVOICES1.tddate BETWEEN {0} AND {1}", params.get("begintddate"), params.get("endtddate"));

        //是否退单
        if (ObjectUtil.isNotEmpty(params.get("hastddate"))) {
            String hastddatestr = Convert.toInt(params.get("hastddate")) == 1 ? "IS NOT NULL" : "IS NULL";
            String hastddateformat = StrUtil.format("IE_INVOICES1.tddate {}", hastddatestr);

            lqw.apply(hastddateformat);
        }
        // 关单状态
        lqw.apply(ObjectUtil.isNotEmpty(bo.getDocstatus()), "f_getdocstatus(v_ie_invoices.InvoiceNo) = {0}", bo.getDocstatus());

        //所属团队
        lqw.like(StringUtils.isNotBlank(bo.getTeamtitle()), VIeInvoices::getTeamtitle, bo.getTeamtitle());

        //委托方物流服务
        lqw.eq(ObjectUtil.isNotEmpty(bo.getPersonid()), VIeInvoices::getPersonid, bo.getPersonid());

        //结算标识
        if (ObjectUtil.isNotEmpty(params.get("jiesuanflag"))) {
            switch (params.get("jiesuanflag").toString()) {
                case "1":
                    //未制作结算单
                    lqw.notExists("SELECT 1 FROM ie_jiesuan_s WHERE v_ie_invoices.InvoiceNo=ie_jiesuan_s.invoiceno");
                    break;
                case "2":
                    //已制作结算单
                    lqw.exists("SELECT 1 FROM ie_jiesuan_s WHERE v_ie_invoices.InvoiceNo=ie_jiesuan_s.invoiceno " +
                        "AND COALESCE(ie_jiesuan_s.othervarchar2, '') = 'N' AND ie_jiesuan_s.auditstatus IN ('D','N','UN','N1','UA')");
                    break;
                case "3":
                    //结算完成
                    lqw.exists("SELECT 1 FROM ie_jiesuan_s WHERE v_ie_invoices.InvoiceNo=ie_jiesuan_s.invoiceno " +
                        "AND ( ie_jiesuan_s.auditstatus LIKE 'Y%' OR ie_jiesuan_s.auditstatus IN ( 'S', 'UP', 'D1', 'S1', 'U1' ))");
                    break;
                case "4":
                    //预结算
                    lqw.exists("SELECT 1 FROM ie_jiesuan_s WHERE v_ie_invoices.InvoiceNo=ie_jiesuan_s.invoiceno " +
                        "AND COALESCE(ie_jiesuan_s.othervarchar2, '') = 'Y'");
                    break;
            }
        }

        //纯服务
        if (ObjectUtil.isNotEmpty(params.get("iscunfuwu"))) {
            if( Convert.toInt(params.get("iscunfuwu")) ==1){
                lqw.exists(StrUtil.format("SELECT 1 FROM IE_InvContactInfo ic LEFT JOIN ie_cmpytinfot ON ic.ContInfoId=ie_cmpytinfot.continfoid AND ic.Controla='B' " +
                    "WHERE v_ie_invoices.InvoiceNo = ic.InvoiceNo AND ie_cmpytinfot.flag = {}", params.get("iscunfuwu")));
            }else{
                lqw.exists(StrUtil.format("SELECT 1 FROM IE_InvContactInfo ic LEFT JOIN ie_cmpytinfot ON ic.ContInfoId=ie_cmpytinfot.continfoid AND ic.Controla='B' " +
                    "WHERE v_ie_invoices.InvoiceNo = ic.InvoiceNo AND (ie_cmpytinfot.flag = 0 or ie_cmpytinfot.flag is null)"));
            }

        }


        lqw.eq(StringUtils.isNotBlank(bo.getContractNo()), VIeInvoices::getContractNo, bo.getContractNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCustomerID()), VIeInvoices::getCustomerID, bo.getCustomerID());
        lqw.eq(StringUtils.isNotBlank(bo.getCreditNo()), VIeInvoices::getCreditNo, bo.getCreditNo());
        lqw.eq(StringUtils.isNotBlank(bo.getBANK()), VIeInvoices::getBANK, bo.getBANK());
        lqw.eq(StringUtils.isNotBlank(bo.getNegoBank()), VIeInvoices::getNegoBank, bo.getNegoBank());
        lqw.eq(bo.getEXPDATE() != null, VIeInvoices::getEXPDATE, bo.getEXPDATE());
        lqw.eq(bo.getIssueDate() != null, VIeInvoices::getIssueDate, bo.getIssueDate());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryCode()), VIeInvoices::getCountryCode, bo.getCountryCode());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryNameC()), VIeInvoices::getCountryNameC, bo.getCountryNameC());
//        lqw.eq(StringUtils.isNotBlank(bo.getCountryNameE()), VIeInvoices::getCountryNameE, bo.getCountryNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryNameE()), VIeInvoices::getCountryCode, bo.getCountryNameE());
        lqw.likeRight(StringUtils.isNotBlank(bo.getCoNameE()), VIeInvoices::getCoNameE, bo.getCoNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getReferenceNo()), VIeInvoices::getReferenceNo, bo.getReferenceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), VIeInvoices::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchRate() != null, VIeInvoices::getExchRate, bo.getExchRate());
        lqw.eq(StringUtils.isNotBlank(bo.getDLVTerm()), VIeInvoices::getDLVTerm, bo.getDLVTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getPayTerm()), VIeInvoices::getPayTerm, bo.getPayTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getExpectDays()), VIeInvoices::getExpectDays, bo.getExpectDays());
        lqw.eq(bo.getLatShipDate() != null, VIeInvoices::getLatShipDate, bo.getLatShipDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDlvPort()), VIeInvoices::getDlvPort, bo.getDlvPort());
        lqw.eq(StringUtils.isNotBlank(bo.getPortShiping()), VIeInvoices::getPortShiping, bo.getPortShiping());
        lqw.eq(StringUtils.isNotBlank(bo.getPortShipCode()), VIeInvoices::getPortShipCode, bo.getPortShipCode());
        lqw.eq(StringUtils.isNotBlank(bo.getPortDesignation()), VIeInvoices::getPortDesignation, bo.getPortDesignation());
        lqw.eq(StringUtils.isNotBlank(bo.getExptport()), VIeInvoices::getExptport, bo.getExptport());
        lqw.eq(StringUtils.isNotBlank(bo.getExptportCode()), VIeInvoices::getExptportCode, bo.getExptportCode());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliverPlace()), VIeInvoices::getDeliverPlace, bo.getDeliverPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtResource()), VIeInvoices::getPdtResource, bo.getPdtResource());
        lqw.eq(StringUtils.isNotBlank(bo.getResourceCode()), VIeInvoices::getResourceCode, bo.getResourceCode());
        lqw.eq(StringUtils.isNotBlank(bo.getTransshipport()), VIeInvoices::getTransshipport, bo.getTransshipport());
//        lqw.eq(StringUtils.isNotBlank(bo.getShipVia()), VIeInvoices::getShipVia, bo.getShipVia());
        if (StringUtils.isNotBlank(bo.getShipVia())) {
            lqw.apply("v_ie_invoices.SHIP_VIA = {0}", bo.getShipVia());
            lqw.apply("IE_INVOICES1.TransTool = {0}", bo.getShipVia());
        }

        lqw.eq(StringUtils.isNotBlank(bo.getTRANSHIPMENT()), VIeInvoices::getTRANSHIPMENT, bo.getTRANSHIPMENT());
        lqw.eq(StringUtils.isNotBlank(bo.getPARTIALSHIPMENT()), VIeInvoices::getPARTIALSHIPMENT, bo.getPARTIALSHIPMENT());
        lqw.eq(StringUtils.isNotBlank(bo.getShipMark()), VIeInvoices::getShipMark, bo.getShipMark());
        lqw.eq(StringUtils.isNotBlank(bo.getCMMSNSIGN2()), VIeInvoices::getCMMSNSIGN2, bo.getCMMSNSIGN2());
//        lqw.eq(bo.getTotalPrice() != null, VIeInvoices::getTotalPrice, bo.getTotalPrice());
        lqw.ge(bo.getBeginTotalPrice() != null && bo.getBeginTotalPrice() != 0, VIeInvoices::getTotalPrice, bo.getBeginTotalPrice());
        lqw.le(bo.getEndTotalPrice() != null && bo.getEndTotalPrice() != 0, VIeInvoices::getTotalPrice, bo.getEndTotalPrice());
        lqw.ge(bo.getBeginTotalPriceA() != null && bo.getBeginTotalPriceA() != 0, VIeInvoices::getTotalPriceA, bo.getBeginTotalPriceA());
        lqw.le(bo.getEndTotalPriceA() != null && bo.getEndTotalPriceA() != 0, VIeInvoices::getTotalPriceA, bo.getEndTotalPriceA());
        lqw.eq(StringUtils.isNotBlank(bo.getSTATUS()), VIeInvoices::getSTATUS, bo.getSTATUS());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), VIeInvoices::getAUDITSTATU, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        lqw.eq(bo.getEmployeeId() != null, VIeInvoices::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getGroupID() != null, VIeInvoices::getGroupID, bo.getGroupID());
        lqw.eq(bo.getDeptId() != null, VIeInvoices::getDeptId, bo.getDeptId());
        lqw.eq(StringUtils.isNotBlank(bo.getCONTRLA()), VIeInvoices::getCONTRLA, bo.getCONTRLA());
        lqw.eq(bo.getEMPID() != null, VIeInvoices::getEMPID, bo.getEMPID());
        lqw.eq(bo.getJHDATE1() != null, VIeInvoices::getJHDATE1, bo.getJHDATE1());
        lqw.eq(StringUtils.isNotBlank(bo.getUserCommit()), VIeInvoices::getUserCommit, bo.getUserCommit());
        lqw.eq(bo.getOtherfee() != null, VIeInvoices::getOtherfee, bo.getOtherfee());
        lqw.like(StringUtils.isNotBlank(bo.getTitleName()), VIeInvoices::getTitleName, bo.getTitleName());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNoTitle()), VIeInvoices::getRefNoTitle, bo.getRefNoTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNoTitle2()), VIeInvoices::getRefNoTitle2, bo.getRefNoTitle2());
        lqw.eq(StringUtils.isNotBlank(bo.getDiscComm()), VIeInvoices::getDiscComm, bo.getDiscComm());
        lqw.eq(bo.getExpNoticSId() != null, VIeInvoices::getExpNoticSId, bo.getExpNoticSId());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno1()), VIeInvoices::getInvoiceno1, bo.getInvoiceno1());
        lqw.eq(bo.getRecamount() != null, VIeInvoices::getRecamount, bo.getRecamount());
        lqw.eq(StringUtils.isNotBlank(bo.getSpecialInvoceno()), VIeInvoices::getSpecialInvoceno, bo.getSpecialInvoceno());
        lqw.eq(bo.getInvoiceType() != null, VIeInvoices::getInvoiceType, bo.getInvoiceType());
        lqw.eq(StringUtils.isNotBlank(bo.getNegotiationFlag()), VIeInvoices::getNegotiationFlag, bo.getNegotiationFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), VIeInvoices::getConamejc, bo.getConamejc());
        lqw.eq(bo.getIsInvTakeOver() != null, VIeInvoices::getIsInvTakeOver, bo.getIsInvTakeOver());
//        lqw.eq(bo.getInvTakeOverDate() != null, VIeInvoices::getInvTakeOverDate, bo.getInvTakeOverDate());
        lqw.eq(bo.getInvTakeOverMan() != null, VIeInvoices::getInvTakeOverMan, bo.getInvTakeOverMan());
        lqw.eq(bo.getIsFinTakeOver() != null, VIeInvoices::getIsFinTakeOver, bo.getIsFinTakeOver());
        lqw.eq(bo.getFinTakeOverDate() != null, VIeInvoices::getFinTakeOverDate, bo.getFinTakeOverDate());
        lqw.eq(bo.getFinTakeOverMan() != null, VIeInvoices::getFinTakeOverMan, bo.getFinTakeOverMan());
        lqw.eq(bo.getInvsid() != null, VIeInvoices::getInvsid, bo.getInvsid());
        lqw.eq(bo.getTeamid() != null, VIeInvoices::getTeamid, bo.getTeamid());
        lqw.eq(bo.getMatchflag() != null, VIeInvoices::getMatchflag, bo.getMatchflag());
        lqw.eq(bo.getWorkdayflag() != null, VIeInvoices::getWorkdayflag, bo.getWorkdayflag());
        lqw.eq(bo.getAgentflag() != null, VIeInvoices::getAgentflag, bo.getAgentflag());
        lqw.eq(bo.getAgentid() != null, VIeInvoices::getAgentid, bo.getAgentid());
        lqw.eq(bo.getShipdate() != null, VIeInvoices::getShipdate, bo.getShipdate());
        lqw.like(StringUtils.isNotBlank(bo.getDestinationPortName()), VIeInvoices::getDestinationPortName, bo.getDestinationPortName());
        lqw.eq(bo.getFlag1() != null, VIeInvoices::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, VIeInvoices::getFlag2, bo.getFlag2());
        lqw.like(StringUtils.isNotBlank(bo.getOrderNo()), VIeInvoices::getOrderNo, bo.getOrderNo());
        lqw.like(StringUtils.isNotBlank(bo.getEcomname()), VIeInvoices::getEcomname, bo.getEcomname());
        lqw.eq(bo.getSettleFlag() != null, VIeInvoices::getSettleFlag, bo.getSettleFlag());
        lqw.apply(bo.getInvoices1contral() != null, "IE_INVOICES1.Contral = {0}", bo.getInvoices1contral());
        lqw.apply(ObjectUtil.isNotEmpty(bo.getInvoices1RefranceNo()), "IE_INVOICES1.RefranceNo = {0}", bo.getInvoices1RefranceNo());
        lqw.apply(ObjectUtil.isNotEmpty(bo.getInvoices1controlb()), "IE_INVOICES1.controlb = {0}", bo.getInvoices1controlb());


        lqw.exists(bo.getJiesuanyuanid() != null,
            StrUtil.format("SELECT 1 FROM v_emp WHERE v_emp.employeeid = v_ie_invoices.employeeid AND v_emp.emp_settle = {}", bo.getJiesuanyuanid()));
        lqw.exists(bo.getEmpdeptid() != null,
            StrUtil.format("SELECT 1 FROM v_emp WHERE v_emp.employeeid = v_ie_invoices.EMPID AND v_emp.deptid = {}", bo.getEmpdeptid()));
        //海关编码
        lqw.exists(params.get("beginPdtNo1") != null && params.get("endPdtNo1") != null,
            StrUtil.format("SELECT 1 FROM IE_INVOICEM WHERE v_ie_invoices.InvoiceNo=IE_INVOICEM.Invoiceno AND IE_INVOICEM.ObjectNo='SD01' AND IE_INVOICEM.PdtNo1 BETWEEN '{}' AND '{}'",
                params.get("beginPdtNo1"), params.get("endPdtNo1")));


        return lqw;
    }

    @Autowired
    CommFuncServiceImpl commFuncServicebean;


    @Override
    public TableDataInfo<VIeInvoicesVo> getvInvoiceList(Integer userid, IeInvoicesBo bo, PageQuery pageQuery) {

        String objectno = "SD01";
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "v_ie_invoices.EmployeeId", "v_ie_invoices.EMPID");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "v_ie_invoices.*,IE_INVOICES1.RefranceNo,IE_INVOICES1.TransTool,IE_INVOICES1.sbdate,IE_INVOICES1.ExportDate,f_getdocstatus(v_ie_invoices.InvoiceNo) as docstatus";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<VIeInvoices> ieInvoicesLambdaQueryWrapper = buildQueryWrapper(bo);

        LoginUser loginUser = LoginHelper.getLoginUser();
        //单独加上租户
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            ieInvoicesLambdaQueryWrapper.apply("v_ie_invoices.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }

        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
            sd01 = StrUtil.format("(v_ie_invoices.EmployeeId = {} or v_ie_invoices.EMPID = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());

        }

        if (StrUtil.isNotBlank(ieInvoicesLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
        } else {
            //没有查询条件  一般情况下
            IniQuerySyntax1 = StrUtil.trim(IniQuerySyntax1);
            ieInvoicesLambdaQueryWrapper.apply(ObjectUtil.isNotEmpty(IniQuerySyntax1),IniQuerySyntax1);

            whereOr = StrUtil.replace(StrUtil.format("{} AND {}", "UPPER ( v_ie_invoices.AUDITSTATU ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", sd01), "IE_INVOICES", "v_ie_invoices");
        }

        Page<VIeInvoicesVo> ieInvoicesVos = baseMapper.getvInvoiceList(field, whereOr, pageQuery.build(), ieInvoicesLambdaQueryWrapper);
        CommTools.clearStrBlank(ieInvoicesVos.getRecords());

//        IPage<VIeInvoicesVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        if (CollUtil.isEmpty(ieInvoicesVos.getRecords())) {
            return TableDataInfo.build();
        }
//
//        ieInvoicesVos.setRecords(MapstructUtils.convert(ieInvoicesVos.getRecords(), VIeInvoicesVo.class));

        return TableDataInfo.build(ieInvoicesVos);
    }
    private final IIeTable3xService ieTable3xService;
    /**
     * 获取导出的 excel 列表数据
     *
     * @param userid
     * @param bo
     * @return
     */
    @Override
    public List<IeInvoicesExcelVo> getExportList(Integer userid, IeInvoicesBo bo) {
        String objectno = "SD01";
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "v_ie_invoices.EmployeeId", "v_ie_invoices.EMPID");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "v_ie_invoices.*,IE_INVOICES1.RefranceNo,IE_INVOICES1.TransTool,IE_INVOICES1.sbdate," +
            "IE_INVOICES1.ExportDate,IE_INVOICES1.controlb,IE_INVOICES1.tddate,IE_INVOICES1.RefranceNo,f_getdocstatus(v_ie_invoices.InvoiceNo) as docstatus," +
            "f_get_empinfo(v_ie_invoices.EmployeeId,'jiesuan_name')  as jiesuanname";

        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<VIeInvoices> ieInvoicesLambdaQueryWrapper = buildQueryWrapper(bo);
        if (StrUtil.isNotBlank(ieInvoicesLambdaQueryWrapper.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            whereOr = StrUtil.replace(sd01, "IE_INVOICES", "v_ie_invoices");
        } else {
            //没有查询条件  一般情况下

            whereOr = StrUtil.replace(StrUtil.format("{} AND {} AND {}", "UPPER ( v_ie_invoices.AUDITSTATU ) NOT IN ( 'Y', 'Y1', 'Y2' ) ", StrUtil.trim(IniQuerySyntax1), sd01), "IE_INVOICES", "v_ie_invoices");
        }

        List<IeInvoicesExcelVo> ieInvoicesExcelVos = baseMapper.getExportList(field, whereOr, ieInvoicesLambdaQueryWrapper);
        CommTools.clearStrBlank(ieInvoicesExcelVos);


        List<PubCountryxVo> pubCountryxList = this.getPubCountryxList();
        Map<String, PubCountryxVo> identityMap = CollStreamUtil.toIdentityMap(pubCountryxList, PubCountryxVo::getCountrynameE);

        for (int i = 0; i < ieInvoicesExcelVos.size(); i++) {
            ieInvoicesExcelVos.get(i).setRowNumber(i + 1);
            // 获取子表信息
            List<HashMap<String, Object>> ieInvoicemList = this.getIEInvoicemList(ieInvoicesExcelVos.get(i).getInvoiceNo(),"SD01");
            CommTools.clearStrBlank(ieInvoicemList);
            //拼接子表商品名
            List<String> pdtNames = CollUtil.distinct(CollUtil.getFieldValues(ieInvoicemList, "PdtName",String.class));
            ieInvoicesExcelVos.get(i).setPdtNames(CollUtil.join(pdtNames, ","));

            //获取商品记录数
            ieInvoicesExcelVos.get(i).setGoodsrecordcount(ieInvoicemList.size());
            //获取商品总体积数

            List<HashMap<String, Object>> ieInvoicemListED11 = this.getIEInvoicemList(ieInvoicesExcelVos.get(i).getInvoiceNo(),"ED11");
            CommTools.clearStrBlank(ieInvoicemListED11);
            BigDecimal volumeSumTotal = ieInvoicemListED11.stream()
                .map(map -> Convert.toBigDecimal(map.get("VolumeSum"), BigDecimal.ZERO))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            Console.log();
            if (Convert.toDouble(volumeSumTotal.toPlainString()) == 0){
                volumeSumTotal = BigDecimal.ZERO;
            }
            ieInvoicesExcelVos.get(i).setTotalvolume(volumeSumTotal);

            //拼接货源地
            List<String> OriginCriterions = CollUtil.distinct(CollUtil.getFieldValues(ieInvoicemList, "OriginCriterion",String.class));
            OriginCriterions = CollUtil.filter(OriginCriterions, StrUtil::isNotBlank);
            if (CollUtil.isEmpty(OriginCriterions)) {
                ieInvoicesExcelVos.get(i).setOriginCriterions("");
            }else{
                ieInvoicesExcelVos.get(i).setOriginCriterions(CollUtil.join(OriginCriterions, ","));
            }

            //拼接大类
            List<String> daleis = CollUtil.distinct(CollUtil.getFieldValues(ieInvoicemList, "dalei",String.class));
            ieInvoicesExcelVos.get(i).setDaleis(CollUtil.join(daleis, ","));
            //获取州名

            Console.log(identityMap);
            PubCountryxVo pubCountryxVo = identityMap.get(ieInvoicesExcelVos.get(i).getCountryNameE());
            if (pubCountryxVo != null) {
                //设置抵运国州
                ieInvoicesExcelVos.get(i).setContinentofdestination(pubCountryxVo.getContinentName());
            }
            //设置贸易国
            PubCountryxVo pubCountryxVo2 = identityMap.get(ieInvoicesExcelVos.get(i).getDiscComm());
            if (pubCountryxVo2 != null) {
                //设置贸易国中文
                ieInvoicesExcelVos.get(i).setCountryoftradecn(pubCountryxVo2.getCountryName());
                //设置贸易州
                ieInvoicesExcelVos.get(i).setContinentoftrade(pubCountryxVo2.getContinentName());
            }



        }

        return ieInvoicesExcelVos;
    }

    /**
     * 检查当前用户是否可以获取信息
     * @param map
     * @return
     */
    @Override
    public boolean checkUser(Map<String, String> map) {


        String invoiceNo = Convert.toStr(map.get("InvoiceNo"));
        if (ObjectUtil.isNull(invoiceNo)){
            throw new ServiceException("请输入正确的发票号");
        }
        Integer userId = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        IeInvoicesBo bo = new IeInvoicesBo();
        bo.setInvoiceNo(invoiceNo);

        TableDataInfo<VIeInvoicesVo> res = this.getvInvoiceList(userId, bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return true;
    }

    /**
     * 获取合作方管理查询列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<Dict> queryHezcxList(IaEmployeexBo bo, PageQuery pageQuery) {
        QueryWrapper<IaEmployeex> query = Wrappers.query();
        Page<Dict> res = baseMapper.queryHezcxList(pageQuery.build(),bo.getEmployeeID());
        return TableDataInfo.build(res);
    }


    /**
     * 获取子表信息
     */
    private List<HashMap<String, Object>> getIEInvoicemList(String InvoiceNo,String Objectno) {
        LambdaQueryWrapper<IeInvoicem> lqw  = Wrappers.lambdaQuery();
        lqw.eq(IeInvoicem::getObjectNo,Objectno);
        lqw.eq(IeInvoicem::getInvoiceno,InvoiceNo);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(99999);
        Page<HashMap<String, Object>> hashMapPage = ieInvoicemMapper.selectVoPageV(pageQuery.build(), lqw);
        return hashMapPage.getRecords();
    }

    private final PubCountryxMapper pubCountryxMapper;
    /**
     * 获取国家地区列表 包含所在州
     */

    private List<PubCountryxVo> getPubCountryxList() {
        List<PubCountryxVo> pubCountryxList = pubCountryxMapper.getlistbyzhou();
        CommTools.clearStrBlank(pubCountryxList);
        return pubCountryxList;
    }


    @Autowired
    private VInvoicesJdMapper vInvoicesJdMapper;

    /**
     * 获取领用单证列表
     *
     * @return
     */
    private LambdaQueryWrapper<VInvoicesJd> buildQueryWrapperLy(VInvoicesJdBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VInvoicesJd> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getIsInvTakeOver() != null, VInvoicesJd::getIsInvTakeOver, bo.getIsInvTakeOver());
        lqw.eq(bo.getIsFinTakeOver() != null, VInvoicesJd::getIsFinTakeOver, bo.getIsFinTakeOver());
        lqw.apply(StringUtils.isNotBlank(bo.getOrderNo()),"OrderNo LIKE {0}","%"+bo.getOrderNo()+"%");
        //单证交接日期
        lqw.between(params.get("beginInvTakeOverDate") != null && params.get("endInvTakeOverDate") != null,
            VInvoicesJd::getInvTakeOverDate, params.get("beginInvTakeOverDate"), params.get("endInvTakeOverDate"));
        //财务交接日期
        lqw.between(params.get("beginFinTakeOverDate") != null && params.get("endFinTakeOverDate") != null,
            VInvoicesJd::getFinTakeOverDate, params.get("beginFinTakeOverDate"), params.get("endFinTakeOverDate"));
        lqw.eq(bo.getInvTakeOverMan() != null, VInvoicesJd::getInvTakeOverMan, bo.getInvTakeOverMan());
        lqw.eq(bo.getFinTakeOverMan() != null, VInvoicesJd::getFinTakeOverMan, bo.getFinTakeOverMan());
        lqw.eq(bo.getConfirmNo() != null, VInvoicesJd::getConfirmNo, bo.getConfirmNo());
//        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceNo()), VInvoicesJd::getInvoiceNo, bo.getInvoiceNo());
        lqw.apply(StringUtils.isNotBlank(bo.getInvoiceNo()),"v_invoices_jd.InvoiceNo like CONCAT('%', {0}, '%')", bo.getInvoiceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getContractNo()), VInvoicesJd::getContractNo, bo.getContractNo());
        lqw.like(StringUtils.isNotBlank(bo.getCoNameE()), VInvoicesJd::getCoNameE, bo.getCoNameE());

        //发票金额
        lqw.apply(params.get("beginTotalPrice") != null && params.get("endTotalPrice") != null,
            "TotalPrice BETWEEN {0} AND {1}", params.get("beginTotalPrice"), params.get("endTotalPrice"));
        //美元金额
        lqw.apply(bo.getBeginTotalPriceA() != null && bo.getEndTotalPriceA() != null,
            "TotalPriceA BETWEEN {0} AND {1}", bo.getBeginTotalPriceA(), bo.getEndTotalPriceA());

        // 预计收汇日期
        lqw.between(params.get("beginJHDATE1") != null && params.get("endJHDATE1") != null,
            VInvoicesJd::getJHDATE1, params.get("beginJHDATE1"), params.get("endJHDATE1"));
        // 已收汇金额
        lqw.between(params.get("beginRecamount") != null && params.get("endRecamount") != null,
            VInvoicesJd::getRecamount, params.get("beginRecamount"), params.get("endRecamount"));
        // 制作日期
        lqw.between(params.get("beginInvoiceDate") != null && params.get("endInvoiceDate") != null,
            VInvoicesJd::getInvoiceDate, params.get("beginInvoiceDate"), params.get("endInvoiceDate"));

        // 客户
        lqw.eq(bo.getEmployeeId() != null, VInvoicesJd::getEmployeeId, bo.getEmployeeId());
        // 审批状态
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), VInvoicesJd::getAUDITSTATU, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        // 执行状态
        lqw.eq(StringUtils.isNotBlank(bo.getSTATUS()), VInvoicesJd::getSTATUS, bo.getSTATUS());
        // 公司简称
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), VInvoicesJd::getConamejc, bo.getConamejc());
        return lqw;
    }

    /**
     * 查询出口单证领用列表
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<VInvoicesJd> getvInvoiceListLy(VInvoicesJdBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VInvoicesJd> ieInvoiceslwq = this.buildQueryWrapperLy(bo);

        String whereOr = "";
        if (StrUtil.isNotBlank(ieInvoiceslwq.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
        } else {
            //没有查询条件  一般情况下
            whereOr = " ( Conform<>'Y' or Conform is null ) AND AUDITSTATU IN ('Y', 'Y1', 'Y2')  AND (EXTRACT ( DAY FROM ( CURRENT_TIMESTAMP :: TIMESTAMP WITH TIME ZONE - InvoiceDate :: TIMESTAMP WITH TIME ZONE ) ) < 60 ) and COALESCE(isInvTakeOver,0) = 0 and STATUS <> 'S'";
            ieInvoiceslwq.apply(whereOr);
        }
        ieInvoiceslwq.eq(VInvoicesJd::getEmpInv, loginUser.getEmployeeid());
        Page<VInvoicesJd> ieInvoicesjds = vInvoicesJdMapper.selectPage(pageQuery.build(), ieInvoiceslwq);
        CommTools.clearStrBlank(ieInvoicesjds.getRecords());
        if (CollUtil.isEmpty(ieInvoicesjds.getRecords())) {
            return TableDataInfo.build();
        }
        return TableDataInfo.build(ieInvoicesjds);
    }


    @Override
    public IeProtocollocVo getProtocolLocinfo(Integer employeeid) {
        String now = DateUtil.now();
        LambdaQueryWrapper<IeProtocolloc> lqw = Wrappers.lambdaQuery(IeProtocolloc.class);
        lqw.eq(IeProtocolloc::getEmployeeID, employeeid);
        lqw.le(IeProtocolloc::getBegindate, now);
        lqw.ge(IeProtocolloc::getEnddate, now);
        List<IeProtocolloc> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            IeProtocolloc ieProtocolloc = list.get(0);
            IeProtocollocVo bean = BeanUtil.toBean(ieProtocolloc, IeProtocollocVo.class);
            return CommTools.clearStrBlankone(bean);
        } else {
            return new IeProtocollocVo();
        }

    }

    /**
     * 预录入单财务交接列表
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<VInvoicesJd> getvInvoiceListCw(VInvoicesJdBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VInvoicesJd> ieInvoiceslwq = this.buildQueryWrapperLy(bo);

        String whereOr = "";
        if (StrUtil.isNotBlank(ieInvoiceslwq.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
        } else {
            //没有查询条件  一般情况下
            whereOr = " ( Conform<>'Y' or Conform is null ) AND AUDITSTATU IN ('Y', 'Y1', 'Y2')  AND (EXTRACT ( DAY FROM ( CURRENT_TIMESTAMP :: TIMESTAMP WITH TIME ZONE - InvoiceDate :: TIMESTAMP WITH TIME ZONE ) ) < 60 ) and COALESCE(isInvTakeOver,0) = 0 and STATUS <> 'S' ";
            ieInvoiceslwq.apply(whereOr);
        }
        ieInvoiceslwq.eq(VInvoicesJd::getEmpSettle, loginUser.getEmployeeid());
        Page<VInvoicesJd> ieInvoicesjds = vInvoicesJdMapper.selectPage(pageQuery.build(), ieInvoiceslwq);


        CommTools.clearStrBlank(ieInvoicesjds.getRecords());
        if (CollUtil.isEmpty(ieInvoicesjds.getRecords())) {
            return TableDataInfo.build();
        }
        return TableDataInfo.build(ieInvoicesjds);
    }


    @Autowired
    private final IeInvoicesMapper ieinvoicesmapper;

    /**
     * 更新CMMSNSIGN1字段
     */
    @Override
    public void updateCmmsnsign1(String InvoiceNo){
        String cmmsnsign1 = this.getCmmsnsign1(InvoiceNo);
        if (ObjectUtil.isNotEmpty(cmmsnsign1)) {
            LambdaUpdateWrapper<IeInvoices> ieInvoiceslwq = Wrappers.lambdaUpdate(IeInvoices.class);
            ieInvoiceslwq.eq(IeInvoices::getInvoiceNo, InvoiceNo);
            ieInvoiceslwq.set(IeInvoices::getCMMSNSIGN1, cmmsnsign1);
            ieinvoicesmapper.update(ieInvoiceslwq);
        }
    }
    /**
     * CMMSNSIGN1 取值判断
     */
    @Override
    public String getCmmsnsign1(String InvoiceNo) {

        String cmmsnsign1 = "N";
        //根据 InvoiceNo 获取出口单证信息
        LambdaQueryWrapper<VIeInvoices> ieInvoiceslwq = Wrappers.lambdaQuery(VIeInvoices.class);
        ieInvoiceslwq.eq(VIeInvoices::getInvoiceNo, InvoiceNo);
        VIeInvoicesVo vIeInvoicesVo = baseMapper.selectVoOne(ieInvoiceslwq);
        CommTools.clearStrBlankone(vIeInvoicesVo);
        if (ObjectUtil.isEmpty(vIeInvoicesVo)) {
            return cmmsnsign1;
        }

        if (!"D".equals(vIeInvoicesVo.getAUDITSTATU())) {
            return cmmsnsign1;
        }

        // 获取商品
        LambdaQueryWrapper<IeInvoicem> lqwDtra0 = Wrappers.lambdaQuery(IeInvoicem.class)
            .eq(IeInvoicem::getInvoiceno, vIeInvoicesVo.getInvoiceNo())
            .eq(IeInvoicem::getObjectNo, "ED11");
        List<IeInvoicemVo> ieInvoicemVos = ieInvoicemMapper.selectVoList(lqwDtra0);


        boolean lb_flag0 = this.getItemDtra0(ieInvoicemVos);
        boolean lb_flaga = this.getItemPdtCodeC(ieInvoicemVos);
        boolean lb_flagb = this.getMainExportCode(vIeInvoicesVo);
        boolean lb_flagc = this.getMainPdtresource(vIeInvoicesVo) || this.getItemPdtresource(ieInvoicemVos);
        boolean lb_flagd = this.getMainAmtCurrency(vIeInvoicesVo);

        if ("D".equals(vIeInvoicesVo.getAUDITSTATU()) && (lb_flag0 && lb_flaga && (lb_flagb || lb_flagc || lb_flagd))) {
            cmmsnsign1 = "C";
        }else if ("D".equals(vIeInvoicesVo.getAUDITSTATU()) && lb_flag0 && (lb_flaga == false || (lb_flaga && lb_flagb == false && lb_flagc == false && lb_flagd == false))) {
            cmmsnsign1 = "H";
        }else if ("D".equals(vIeInvoicesVo.getAUDITSTATU()) && (lb_flag0 == false && lb_flaga && (lb_flagb || lb_flagc || lb_flagd))) {
            cmmsnsign1 = "Y";
        }

        return cmmsnsign1;
    }

//    @Autowired
//    private CommFuncMapper commFuncMapper;

    private final IIeJiesuanSService ieJiesuanSService;
    @Override
    public Map<String, Object> getFpinfo(String invoiceNo) {
        HashMap<String, Object> ret = MapUtil.newHashMap();

        //用InvoiceNo查询发票号
        LambdaQueryWrapper<VIeInvoices> law = Wrappers.lambdaQuery(VIeInvoices.class);
        law.eq(VIeInvoices::getInvoiceNo, invoiceNo);
        VIeInvoices invo = Db.getOne(law);
        CommTools.clearStrBlankone(invo);

        //查询 ie_Invoices1
        LambdaQueryWrapper<IeInvoices1> law1 = Wrappers.lambdaQuery(IeInvoices1.class);
        law1.eq(IeInvoices1::getInvoiceNo, invoiceNo);
        IeInvoices1 ieinvoices1 = Db.getOne(law1);
        CommTools.clearStrBlankone(ieinvoices1);


        //查询 IE_protocolLoc
        LambdaQueryWrapper<IeProtocolloc> lawIeProtocolloc = Wrappers.lambdaQuery(IeProtocolloc.class);
        lawIeProtocolloc.eq(IeProtocolloc::getConamejc, invo.getConamejc())
            .eq(IeProtocolloc::getEmployeeID, invo.getEmployeeId())
            .le(IeProtocolloc::getBegindate, ieinvoices1.getExportDate())
            .ge(IeProtocolloc::getEnddate, ieinvoices1.getExportDate());
        IeProtocolloc ieProtocollocone = Db.getOne(lawIeProtocolloc);
        if (ObjectUtil.isEmpty(ieProtocollocone)) {
            ieProtocollocone = new IeProtocolloc();
        } else {
            CommTools.clearStrBlankone(ieProtocollocone);
        }
        // 获取FOB报关金额
        BigDecimal totalpricebg = ieJiesuanSService.getTotalpricebg(invo, ieinvoices1);


        //获取汇率
//        HashMap<String, Object> huilv = MapUtil.newHashMap();
//        huilv = commFuncMapper.getExchangeRate("USD", invo.getCurrencyCode(), DateUtil.format(ieinvoices1.getExportDate(), "yyyy-MM-dd"), 0);
//        if (ObjectUtil.isEmpty(huilv)) {
//            huilv.put("exchrate", "1.0");
//        }
//        invo.setInvoiceDate(ieinvoices1.getExportDate());
//        invo.setExchRate(Convert.toBigDecimal(huilv.get("exchrate")).stripTrailingZeros());
        ret.put("invo", invo);
        ret.put("ieinvoices1", ieinvoices1);
        ret.put("ieProtocollocone", ieProtocollocone);
        ret.put("totalpricebg", NumberUtil.decimalFormat("#.##",Convert.toDouble(totalpricebg)));
        return ret;
    }




    /**
     * 判断是否存在0退税率商品  ie_invoicem表，objectno=’ED11’记录中，存在dtra=0，则为true,否则为false
     *
     * @return
     */
    private boolean getItemDtra0(List<IeInvoicemVo> vIeInvoicesVo) {
        BigDecimal zero = BigDecimal.ZERO;
        for (IeInvoicemVo vo : vIeInvoicesVo) {
            if (vo.getDtra() != null && vo.getDtra().compareTo(zero) == 0) {
                return true;
            }
        }
        return false;

    }

    /**
     * 判断Hs编码
     * lb_flaga ,ie_invoicem表，objectno=’ED11’记录中，存在HS编码前2位为：39，41，42，43，48，49，56，57，58，59，60，61，62，63，64，65，85，94，则为true,否则为false
     *
     * @return
     */
    private boolean getItemPdtCodeC(List<IeInvoicemVo> vIeInvoicesVo) {
        // 定义HS编码前两位的集合
        String[] hsCodes = {"39", "41", "42", "43", "48", "49", "56", "57", "58", "59", "60", "61", "62", "63", "64", "65", "85", "94"};
        for (IeInvoicemVo vo : vIeInvoicesVo) {
            if (vo.getPdtNo1() != null && vo.getPdtNo1().length() >= 2) {
                String prefix = vo.getPdtNo1().substring(0, 2);
                if (CollUtil.contains(Convert.toList(hsCodes), prefix)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 3.lb_flagb, 出口发票主表exptport字段，出口口岸为：DAPENG、SHENZHEN、SHEKOU、TINAJIN，则为true,否则为false
     *
     * @return
     */
    private boolean getMainExportCode(VIeInvoicesVo vIeInvoicesVo) {
        // 定义出口口岸的集合
        String[] exportPorts = {"DAPENG", "SHENZHEN", "SHEKOU", "TINAJIN"};
        // 检查exptport属性是否在集合中
        return CollUtil.contains(Convert.toList(exportPorts), vIeInvoicesVo.getExptport());
    }

    /**
     * 4.lb_flagc, 出口发票主表pdtresource字段，货源地包含以下中文的：江西，河南，河北，象山，绍兴，湖南，重庆，福建，天津，则为true,否则为False
     *
     * @return
     */
    private boolean getMainPdtresource(VIeInvoicesVo vIeInvoicesVo) {
        // 定义货源地的集合
        String[] pdtResources = {"江西", "河南", "河北", "象山", "绍兴", "湖南", "重庆", "福建", "天津"};
        // 使用Hutool工具检查pdtresource属性是否包含集合中的任何一个字符串
        return vIeInvoicesVo.getPdtResource() != null && StrUtil.containsAny(vIeInvoicesVo.getPdtResource(), pdtResources);
    }


    /**
     * 检查商品的货源地
     * @param ieInvoicemVos
     * @return
     */
    private boolean getItemPdtresource(List<IeInvoicemVo> ieInvoicemVos) {
        // 定义货源地的集合
        String[] pdtResources = {"江西", "河南", "河北", "象山", "绍兴", "湖南", "重庆", "福建", "天津"};
        for (IeInvoicemVo vo : ieInvoicemVos) {
            if (vo.getOriginCriterion() != null) {
                if (StrUtil.containsAny(vo.getOriginCriterion(), pdtResources)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 5.lb_flagd ，出口发票主表currencycode、totalprice字段，单证总金额大于：50000美金、45000欧元，330000人民币，380000港币，5300000日元，则为true,否则为false
     *
     * @return
     */

    private boolean getMainAmtCurrency(VIeInvoicesVo vIeInvoicesVo) {
        if (vIeInvoicesVo.getCurrencyCode() != null && vIeInvoicesVo.getTotalPrice() != null) {
            switch (vIeInvoicesVo.getCurrencyCode()) {
                case "USD":
                    return vIeInvoicesVo.getTotalPrice().compareTo(BigDecimal.valueOf(50000)) > 0;
                case "EUR":
                    return vIeInvoicesVo.getTotalPrice().compareTo(BigDecimal.valueOf(45000)) > 0;
                case "CNY":
                    return vIeInvoicesVo.getTotalPrice().compareTo(BigDecimal.valueOf(330000)) > 0;
                case "HKD":
                    return vIeInvoicesVo.getTotalPrice().compareTo(BigDecimal.valueOf(380000)) > 0;
                case "JPY":
                    return vIeInvoicesVo.getTotalPrice().compareTo(BigDecimal.valueOf(5300000)) > 0;
                default:
                    return false;
            }
        }
        return false;
    }


}




