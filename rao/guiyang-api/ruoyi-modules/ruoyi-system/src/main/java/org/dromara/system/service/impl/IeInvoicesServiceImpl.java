package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.*;
import org.dromara.system.mapper.HrDepartmentxMapper;
import org.dromara.system.mapper.IeFileprocessMapper;
import org.dromara.system.mapper.IeInvoicesMapper;
import org.dromara.system.mapper.IeJiesuanSMapper;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.dromara.system.tools.NumberToWordsConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

/**
 * 出口单证制作Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-06
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvoicesServiceImpl implements IIeInvoicesService {
    @Autowired
    private final IeInvoicesMapper baseMapper;
    @Autowired
    private final HrDepartmentxMapper hrDepartmentxMapper;
    private final IAcctCurrencycodeService acctCurrencycodeService;
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final IIeInvoices1Service ieInvoices1Service;
    private final IIeInvoiceAttach1Service ieInvoiceAttach1Service;
    private final IIeInvoicemService ieInvoicemService;
    private final IIeCmpytinfotService ieCmpytinfotService;
    private final IIeInvcontactinfoService ieInvcontactinfoService;
    private final HrEmployeexService hremployeexService;
    private final IeJiesuanSMapper ieJiesuanSService;
    @Autowired
    private final IIeFileprocessService ieFileprocessService;
    @Autowired
    private final IeFileprocessMapper ieFileprocessMapper;
    @Autowired
    CommFuncServiceImpl commFuncServicebean;
    @Autowired
    private CommFuncServiceImpl commFuncService;

    /**
     * 查询出口单证制作
     *
     * @param InvoiceNo 主键
     * @return 出口单证制作
     */
    @Override
    public IeInvoicesVo queryById(String InvoiceNo) {

        return baseMapper.selectVoById(InvoiceNo);
    }

    @Override
    public IeInvoicesVo queryByInvsid(Long invsid) {
        IeInvoicesBo ieInvoicesBo = new IeInvoicesBo();
        ieInvoicesBo.setInvsid(invsid);
        LambdaQueryWrapper<IeInvoices> lqw = buildQueryWrapper(ieInvoicesBo);
        return baseMapper.selectVoOne(lqw);
    }

    /**
     * 分页查询出口单证制作列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证制作分页列表
     */
    @Override
    public TableDataInfo<IeInvoicesVo> queryPageList(IeInvoicesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoices> lqw = buildQueryWrapper(bo);
        Page<IeInvoicesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口单证制作列表
     *
     * @param bo 查询条件
     * @return 出口单证制作列表
     */
    @Override
    public List<IeInvoicesVo> queryList(IeInvoicesBo bo) {
        LambdaQueryWrapper<IeInvoices> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvoices> buildQueryWrapper(IeInvoicesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceNo()), IeInvoices::getInvoiceNo, bo.getInvoiceNo());
        lqw.eq(bo.getInvsid() != null, IeInvoices::getInvsid, bo.getInvsid());
        lqw.eq(bo.getInvoiceDate() != null, IeInvoices::getInvoiceDate, bo.getInvoiceDate());
        lqw.eq(StringUtils.isNotBlank(bo.getCreditNo()), IeInvoices::getCreditNo, bo.getCreditNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryNameC()), IeInvoices::getCountryNameC, bo.getCountryNameC());
        lqw.eq(StringUtils.isNotBlank(bo.getDLVTerm()), IeInvoices::getDLVTerm, bo.getDLVTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getPayTerm()), IeInvoices::getPayTerm, bo.getPayTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getExptport()), IeInvoices::getExptport, bo.getExptport());
        lqw.eq(StringUtils.isNotBlank(bo.getShipVia()), IeInvoices::getShipVia, bo.getShipVia());
        lqw.eq(bo.getTotalPrice() != null, IeInvoices::getTotalPrice, bo.getTotalPrice());
        lqw.eq(StringUtils.isNotBlank(bo.getSTATUS()), IeInvoices::getSTATUS, bo.getSTATUS());
        lqw.eq(bo.getEmployeeId() != null, IeInvoices::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getDeptId() != null, IeInvoices::getDeptId, bo.getDeptId());
        lqw.eq(bo.getEMPID() != null, IeInvoices::getEMPID, bo.getEMPID());
        lqw.eq(bo.getJHDATE1() != null, IeInvoices::getJHDATE1, bo.getJHDATE1());
        lqw.eq(bo.getRecamount() != null, IeInvoices::getRecamount, bo.getRecamount());
        lqw.eq(StringUtils.isNotBlank(bo.getNegotiationFlag()), IeInvoices::getNegotiationFlag, bo.getNegotiationFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeInvoices::getConamejc, bo.getConamejc());
        lqw.eq(bo.getIsInvTakeOver() != null, IeInvoices::getIsInvTakeOver, bo.getIsInvTakeOver());
        lqw.eq(bo.getInvTakeOverDate() != null, IeInvoices::getInvTakeOverDate, bo.getInvTakeOverDate());
        lqw.eq(bo.getFinTakeOverDate() != null, IeInvoices::getFinTakeOverDate, bo.getFinTakeOverDate());
        return lqw;
    }

    /**
     * 新增出口单证制作
     *
     * @param bo 出口单证制作
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoicesBo bo) {


        //获取headerid
        if (ObjectUtil.isNotEmpty(bo.getDeptId())) {
            QueryWrapper<HrDepartmentx> qw = new QueryWrapper<>();
            qw.eq("DeptID", bo.getDeptId());
            qw.select("HeaderID");
            HrDepartmentx hrDepartmentx = hrDepartmentxMapper.selectOne(qw);
            if (ObjectUtil.isNotEmpty(hrDepartmentx)) {
                bo.setTeamid(hrDepartmentx.getHeaderid());
            }

        }

        IeInvoices add = MapstructUtils.convert(bo, IeInvoices.class);


        add.setObjectNo("SD01");
        add.setAUDITSTATU("D");
        add.setCONTRLB("N");
        add.setContrlc("0");
        add.setCMMSNSIGN1("N");
        add.setIsInvTakeOver("0");
        add.setIsFinTakeOver("0");
        add.setInvoiceDate(DateUtil.date());
        add.setCONTRLA("Agent");
        add.setMatchflag("0");
        add.setOrderType("代理出口");
        add.setPrmyScny("Y");
        add.setContainComm("Y");
        add.setCOMMAMOUNT1(BigDecimal.valueOf(0.00));
        add.setCOMMAMOUNT2(BigDecimal.valueOf(0.00));
        add.setSettleFlag("N");
        add.setControld("B");
        add.setAgentType("N");
        add.setOrderTypNo("2");

        //金额大写
        String codebizhong = "U.S. DOLLARS";
        if (add.getCurrencyCode() != null) {
            AcctCurrencycodeVo acctCurrencycodeVo = acctCurrencycodeService.queryById(add.getCurrencyCode());
            codebizhong = acctCurrencycodeVo.getCurrencynameE();
        }
        if (add.getTotalPrice() != null && add.getTotalPrice() > 0) {
            String aw = StrUtil.format("SAY  {} {} ONLY", NumberToWordsConverter.convert(Convert.toDouble(add.getTotalPrice())), codebizhong);
            add.setTotalAmountW(aw);
        }

        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInvsid(add.getInvsid());
        }
        return flag;
    }

    /**
     * 修改出口单证制作
     *
     * @param bo 出口单证制作
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoicesBo bo) {
        IeInvoices update = MapstructUtils.convert(bo, IeInvoices.class);
        validEntityBeforeSave(update);

        //金额大写
        String codebizhong = "U.S. DOLLARS";
        if (update.getCurrencyCode() != null) {
            AcctCurrencycodeVo acctCurrencycodeVo = acctCurrencycodeService.queryById(update.getCurrencyCode());
            codebizhong = acctCurrencycodeVo.getCurrencynameE();
        }
        if (update.getTotalPrice() != null && update.getTotalPrice() > 0) {
            String aw = StrUtil.format("SAY {} {} ONLY", NumberToWordsConverter.convert(Convert.toDouble(update.getTotalPrice())), codebizhong);
            update.setTotalAmountW(aw);
        }
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoices entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口单证制作信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 保存前的检查
     */
    @Override
    public List<HashMap<String, Object>> checkBfSave(JSONObject param) {


        IeInvoicesBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicesBo.class);
        //校验发票号
        this.checkInvo(ieInvoicesBo.getInvoiceNo());

        //校验自理报关(主表refnotitle2)、新上行(主表cmmsnsign2)、所属团队(主表teamid)、部门(主表deptid)、业务员(主表employeeid)不能为空
        // 新增校验逻辑
        List<String> missingFields = new ArrayList<>();

        // 自理报关（refnotitle2）
        if (StringUtils.isEmpty(ieInvoicesBo.getRefNoTitle2())) {
            missingFields.add("自理报关(主表refnotitle2)");
        }
        // 新上行（cmmsnsign2）
//        if (StringUtils.isEmpty(ieInvoicesBo.getCMMSNSIGN2())) {
//            missingFields.add("新上行(主表cmmsnsign2)");
//        }
        // 所属团队（teamid） TODO 测试先注释 20250714 xsx
//        if (ObjectUtil.isNull(ieInvoicesBo.getTeamid()) || ieInvoicesBo.getTeamid() == 0) {
//            missingFields.add("所属团队(主表teamid)");
//        }

        // 部门（deptid）
        if (ObjectUtil.isNull(ieInvoicesBo.getDeptId()) || ieInvoicesBo.getDeptId() == 0) {
            missingFields.add("部门(主表deptid)");
        }

        // 业务员（employeeid）
        if (ObjectUtil.isNull(ieInvoicesBo.getEmployeeId()) || ieInvoicesBo.getEmployeeId() == 0) {
            missingFields.add("业务员(主表employeeid)");
        }

        // 如果有缺失字段则抛出异常
        if (!missingFields.isEmpty()) {
            throw new ServiceException("以下字段不能为空：" + String.join("、", missingFields));
        }

        //3、校验委托方是否处于冻结状态,是则不允许保存单证，校验sql：Select jgcityid Into :ll_jgcityid From hr_employeex Where employeeid = :ll_employeeid，如果ll_jgcityid=1，提示’ 委托方已冻结,请先核对’，程序回退
        LambdaQueryWrapper<HrEmployeex> lqw = Wrappers.lambdaQuery(HrEmployeex.class);
        lqw.select(HrEmployeex::getJgcityid)
            .eq(HrEmployeex::getEmployeeid, ieInvoicesBo.getEmployeeId());
        HrEmployeex hrEmployeex = hremployeexService.getOne(lqw);
        if (ObjectUtil.isNotNull(hrEmployeex) && hrEmployeex.getJgcityid() == 1) {
            throw new ServiceException("委托方已冻结，,请先核对");
        }
        //4、主表source_objectno不等于BG01时，shipmark(唛头)不能为空，程序回退
        if (!"BG01".equals(ieInvoicesBo.getSourceObjectno()) && StrUtil.isBlank(ieInvoicesBo.getShipMark())) {
            throw new ServiceException("主表source_objectno不等于BG01时，shipmark(唛头)不能为空");
        }
        //5、如果出口发票号项下存在付款记录(校验SQL：Select Count(*) Into :ll_count From ie_paymentm Where invoicno = :ls_invoiceno)，则主表status(状态)不能为S(终止状态)，程序回退
        LambdaQueryWrapper<IePaymentm> paymlqw = Wrappers.lambdaQuery(IePaymentm.class);
        paymlqw.eq(IePaymentm::getInvoicNo, ieInvoicesBo.getInvoiceNo());
        long paymlqwcount = Db.count(paymlqw);
        if (paymlqwcount > 0 && ieInvoicesBo.getSTATUS().equals("S")) {
            throw new ServiceException("出口发票号项下存在付款记录，主表status(状态)不能为S(终止状态)");
        }
        //校验运抵国(countrynamee)、贸易国(disccomm)是否为制裁国家,校验SQL：Select Count(*) Into :ll_count1 From ie_sys_risk_basedata Where (namec = :ls_tmp1 Or namee = :ls_tmp1) And isnull(useflag,0) = 1 And reftype = 'ZCGJ'，记录数大于1，
        if (StrUtil.isNotBlank(ieInvoicesBo.getCountryNameE())) {
            LambdaQueryWrapper<IeSysRiskBasedata> risklqw = Wrappers.lambdaQuery(IeSysRiskBasedata.class);
            risklqw.eq(IeSysRiskBasedata::getReftype, "ZCGJ")
                .eq(IeSysRiskBasedata::getUseflag, 1)
                .and(
                    j -> j.eq(IeSysRiskBasedata::getNamec, ieInvoicesBo.getCountryNameE()).or().eq(IeSysRiskBasedata::getNamee, ieInvoicesBo.getCountryNameE())
                );

            long risklqwtcount = Db.count(risklqw);
            if (risklqwtcount > 0) {
                throw new ServiceException("运抵国为制裁国家!");
            }
        }

        if (StrUtil.isNotBlank(ieInvoicesBo.getDiscComm())) {
            LambdaQueryWrapper<IeSysRiskBasedata> risklqw = Wrappers.lambdaQuery(IeSysRiskBasedata.class);
            risklqw.eq(IeSysRiskBasedata::getReftype, "ZCGJ")
                .eq(IeSysRiskBasedata::getUseflag, 1)
                .and(
                    j -> j.eq(IeSysRiskBasedata::getNamec, ieInvoicesBo.getDiscComm()).or().eq(IeSysRiskBasedata::getNamee, ieInvoicesBo.getDiscComm())
                );
            long risklqwtcount = Db.count(risklqw);
            if (risklqwtcount > 0) {
                throw new ServiceException("贸易国为制裁国家!");
            }

        }

        //代班标记勾选(agentflag=1)，代班人必须有值(agentid<0),提示‘代班标记勾选时代班人不能为空，请录入!’
        if (ObjectUtil.isNotEmpty(ieInvoicesBo.getAgentflag()) && ieInvoicesBo.getAgentflag() == 1 && (ieInvoicesBo.getAgentid() == null || ieInvoicesBo.getAgentid() == 0)) {
            throw new ServiceException("代班标记勾选时代班人不能为空，请录入!");
        }

        IeInvoices1Bo ieInvoices1bo = BeanUtil.toBean(param.get("IeInvoices1"), IeInvoices1Bo.class);
        if (ObjectUtil.isNull(ieInvoices1bo)) {
            throw new ServiceException("报关信息为空,请检查!");
        }

        //费用结清(flag1)，退单日期(tddate),退单日期不为空时，费用结清标记也不能为空，提示‘退单日期不为空，费用结清标记也不能为空，请处理!’
        if (ObjectUtil.isNotEmpty(ieInvoices1bo.getTddate()) && ObjectUtil.isEmpty(ieInvoicesBo.getFlag1())) {
            throw new ServiceException("退单日期不为空，费用结清标记也不能为空，请处理!");
        }

        //公司简称(conamejc),外综申报(flag2)，提示’ 公司简称为HYIE，外综申报标记不能为空，请处理!’
        if (StrUtil.equals(ieInvoicesBo.getConamejc(), "HYIE") && ObjectUtil.isEmpty(ieInvoicesBo.getFlag2())) {
            throw new ServiceException("公司简称为HYIE，外综申报标记不能为空，请处理!");
        }
        IeInvcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("C"), IeInvcontactinfoBo.class);
        //12.客户资料(coname)，公司名称不能为空,提示’ 客户公司名不能为空!’,程序回退
        if (StrUtil.isBlank(kehu.getCoName())) {
            throw new ServiceException("联系信息的客户资料中,公司名不能为空!");
        }
        //13.判断客户名称是否存在于外商黑名单中，校验sql：Select Count(*) Into :ll_count From ie_contact_blacklist Where coname = :ls_coname And doctype = 'WSHMD'
        //And flag1 = 1 And auditstatus In ('Y','Y1','Y2'),如果大于0，则提示’ ls_coname+'名称存在于外商黑名单中,请注意!’，程序回退
        LambdaQueryWrapper<IeContactBlacklist> lqwWSHMD = Wrappers.lambdaQuery(IeContactBlacklist.class);
        lqwWSHMD.eq(IeContactBlacklist::getDoctype, "WSHMD")
            .eq(IeContactBlacklist::getFlag1, 1)
            .in(IeContactBlacklist::getAuditstatus, "Y", "Y1", "Y2")
            .eq(IeContactBlacklist::getConame, ieInvoicesBo.getCoNameE());
        long countlqwWSHMD = Db.count(lqwWSHMD);
        if (countlqwWSHMD > 0) {
            throw new ServiceException(kehu.getCoName() + "名称存在于外商黑名单中,请注意!");
        }
        //如果退单日期(tddate)不为空，则出口日期(exportdate)、申报日期(sbdate)、报关单号(refranceno)均不能为空，否则不允许保存
        if (ObjectUtil.isNotEmpty(ieInvoices1bo.getTddate())) {
            if (ObjectUtil.isNull(ieInvoices1bo.getExportDate()) || ObjectUtil.isNull(ieInvoices1bo.getSbdate()) || StrUtil.isBlank(ieInvoices1bo.getRefranceNo())) {
                throw new ServiceException("退单日期不为空，出口日期、申报日期、报关单号均不能为空，否则不允许保存!");
            }
        }


        return List.of();
    }

    /**
     * 检查商品
     *
     * @param param
     * @return
     */
    @Override
    public List<HashMap<String, Object>> checkPdt(JSONObject param) {
        // 检查 商品
        JSONArray allRecords = param.getJSONObject("IeInvoicem").getJSONArray("allRecords");

        IeInvoicesBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicesBo.class);

        List<HashMap<String, Object>> ret = CollUtil.newArrayList();

        allRecords.forEach(obj -> {
            JSONObject parseObj = JSONUtil.parseObj(obj);
            //检查商品编码不能为空，不能少于10位
            if (StrUtil.isBlank(parseObj.getStr("PdtNo1"))) {
                throw new ServiceException("商品编码不能为空");
            }
            if (StrUtil.length(parseObj.getStr("PdtNo1")) < 10) {
                throw new ServiceException(parseObj.getStr("PdtNo1") + " 商品编码不能不能少于10位");
            }
            String PdtNo1 = Convert.toStr(parseObj.getStr("PdtNo1"));


            IeInvoicemBo ieInvoicemBo = new IeInvoicemBo();
            ieInvoicemBo.setPdtNo1(PdtNo1);
            String s = ieInvoicemService.checkIsJMLY(ieInvoicemBo);
            if (StrUtil.equals("1", s)) {
                HashMap<String, Object> temp = MapUtil.newHashMap();
                temp.put("title", "校验军民两用");
                temp.put("msg", StrUtil.format("{}商品涉及军民两用物资,请核对!", PdtNo1));
                ret.add(temp);
            }
        });
        List<String> pdtNo1s = CollUtil.getFieldValues(allRecords, "PdtNo1",String.class);
        List<HashMap<String, Object>> hashMaps = this.checkXZGJBM(ieInvoicesBo, pdtNo1s);
        if (CollUtil.isNotEmpty(hashMaps)) {
            CollUtil.addAll(ret, hashMaps);
        }

        ArrayList<HashMap<String, Object>> distinct = CollUtil.distinct(ret);

        return distinct;
    }

    /**
     * 校验发票号不能为空，不能有特殊字符包括：括号，单引号，多引号，逗号，
     *
     * @param invo
     */

    @Override
    public void checkInvo(String invo) {
        if (StrUtil.isBlank(invo)) {
            throw new ServiceException("发票号不能为空");
        }
        if (StrUtil.containsAny(invo, "‘", "”", "'", "\"", "(", ")", "（", "）", ",", "，")) {
            throw new ServiceException("发票号不能有特殊字符(‘,”)，包括：括号，单引号，多引号，逗号。");
        }

    }

    /**
     * 检查限制国家海关编码
     *
     * @param invoicesBo 表单对象
     * @param PdtNo1s     商品编码 也就是海关编码
     * @return
     */
    @Override
    public List<HashMap<String, Object>> checkXZGJBM(IeInvoicesBo invoicesBo, List<String> PdtNo1s) {
        ArrayList<HashMap<String, Object>> ret = CollUtil.newArrayList();
        if (ObjectUtil.isEmpty(invoicesBo.getCountryNameE()) && ObjectUtil.isEmpty(invoicesBo.getDiscComm()) && CollUtil.isEmpty(PdtNo1s)) {
            return ret;
        }
        if (ObjectUtil.isEmpty(invoicesBo.getInvoiceDate())) {
            throw new ServiceException("制单日期InvoiceDate不能为空");
        }

        String StrF = "";
        //1. 先判断运抵国和贸易国
        ArrayList<HashMap<String, Object>> retCountryNameE = CollUtil.newArrayList();
        if (ObjectUtil.isNotEmpty(invoicesBo.getCountryNameE())) {
            List<IeContactBlacklistVo> checkXZGJlist = baseMapper.checkXZGJ(invoicesBo.getInvoiceDate(),invoicesBo.getCountryNameE());

            if (CollUtil.isNotEmpty(checkXZGJlist)){
                StrF = StrUtil.format("{}国家", invoicesBo.getCountryNameE());
                for (IeContactBlacklistVo ieContactBlacklistVo : checkXZGJlist) {
                    if (PdtNo1s.contains(ieContactBlacklistVo.getHscode())){
                        HashMap<String, Object> tempmap = MapUtil.newHashMap();
                        tempmap.put("title", "校验限制国家海关编码");
                        String msg = StrUtil.format("{}{}海关编码是限制国家与产品!请注意风险", StrF,ieContactBlacklistVo.getHscode());
                        tempmap.put("msg", msg);
                        retCountryNameE.add(tempmap);
                    }

                }
                if (CollUtil.isEmpty(retCountryNameE)){
                    StrF += "是限制国家!请注意风险";
                    HashMap<String, Object> tempmap = MapUtil.newHashMap();
                    tempmap.put("title", "校验限制国家海关编码");
                    tempmap.put("msg", StrF);
                    retCountryNameE.add(tempmap);
                }
            }
        }
        StrF = "";
        ArrayList<HashMap<String, Object>> retDiscComm = CollUtil.newArrayList();
        if (ObjectUtil.isNotEmpty(invoicesBo.getDiscComm())) {
            List<IeContactBlacklistVo> checkXZGJlist = baseMapper.checkXZGJ(invoicesBo.getInvoiceDate(),invoicesBo.getDiscComm());
            if (CollUtil.isNotEmpty(checkXZGJlist)){
                StrF = StrUtil.format("{}国家", invoicesBo.getDiscComm());
                for (IeContactBlacklistVo ieContactBlacklistVo : checkXZGJlist) {
                    if (PdtNo1s.contains(ieContactBlacklistVo.getHscode())){
                        HashMap<String, Object> tempmap = MapUtil.newHashMap();
                        tempmap.put("title", "校验限制国家海关编码");
                        String msg = StrUtil.format("{}{}海关编码是限制国家与产品!请注意风险", StrF,ieContactBlacklistVo.getHscode());
                        tempmap.put("msg", msg);
                        retDiscComm.add(tempmap);
                    }

                }
                if (CollUtil.isEmpty(retDiscComm)){
                    StrF += "是限制国家!请注意风险";
                    HashMap<String, Object> tempmap = MapUtil.newHashMap();
                    tempmap.put("title", "校验限制国家海关编码");
                    tempmap.put("msg", StrF);
                    retDiscComm.add(tempmap);
                }
            }
        }

        //判断商品是否存在限制
        ArrayList<HashMap<String, Object>> retPdtNo1 = CollUtil.newArrayList();
        if (CollUtil.isNotEmpty(PdtNo1s)){
            LambdaQueryWrapper<IeContactBlacklist> lqw = Wrappers.lambdaQuery(IeContactBlacklist.class);
            lqw.eq(IeContactBlacklist::getDoctype,"XZGJBM").eq(IeContactBlacklist::getFlag1,1).isNull(IeContactBlacklist::getCountrynamee)
                .gt(IeContactBlacklist::getValiddate,invoicesBo.getInvoiceDate()).in(IeContactBlacklist::getHscode,PdtNo1s);
            List<IeContactBlacklist> list = Db.list(lqw);
            if (CollUtil.isNotEmpty(list)){
                for (IeContactBlacklist ieContactBlacklist : list){
                    HashMap<String, Object> tempmap = MapUtil.newHashMap();
                    tempmap.put("title", "校验限制国家海关编码");
                    String msg = StrUtil.format("{}海关编码是限制产品!请注意风险",ieContactBlacklist.getHscode());
                    tempmap.put("msg", msg);
                    retPdtNo1.add(tempmap);
                }
            }
        }
        ret.addAll(retCountryNameE);
        ret.addAll(retDiscComm);
        ret.addAll(retPdtNo1);

        return ret;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public IeInvoicesBo add(JSONObject param, boolean vaild) {


        LoginUser loginUser = LoginHelper.getLoginUser();


        // 保存时候判断 报关单号是否重 RefranceNo
        IeInvoices1Bo ieInvoices1 = BeanUtil.toBean(param.get("IeInvoices1"), IeInvoices1Bo.class);
        if (StrUtil.isNotBlank(ieInvoices1.getRefranceNo())) {
            LambdaQueryWrapper<IeInvoices1> lqwcheck = Wrappers.lambdaQuery(IeInvoices1.class);
            lqwcheck.eq(IeInvoices1::getRefranceNo, ieInvoices1.getRefranceNo());
            lqwcheck.ne(IeInvoices1::getInvoiceNo, ieInvoices1.getInvoiceNo());
            long count = Db.count(lqwcheck);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复报关单号");
            }
        }


        // TODO 这里要写表单验证
//                ValidatorUtils.validate(bo, AddGroup.class);

        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }

        //添加主表数据
        JSONObject ieInvoicesJSON = param.getJSONObject("IeInvoices");
        ieInvoicesJSON.set("EMPID", loginUser.getEmployeeid());
        IeInvoicesBo ieInvoicesBo = BeanUtil.toBean(ieInvoicesJSON, IeInvoicesBo.class);

        // 判断出口单证号是否重复
        LambdaQueryWrapper<IeInvoices> lqwcheckinvono = Wrappers.lambdaQuery(IeInvoices.class);
        lqwcheckinvono.eq(IeInvoices::getInvoiceNo, ieInvoicesBo.getInvoiceNo());
        long count = Db.count(lqwcheckinvono);
        if (count >= 1) {
            throw new ServiceException("数据库存在重复出口发票号");
        }

        if (vaild){
            this.checkBfSave(param);
        }



        String personid = ieInvoicesJSON.getStr("personid");
        if (StrUtil.isNotBlank(personid) && ieInvoicesBo.getEmployeeId() != null) {
            LambdaUpdateWrapper<IaEmployeex> iaEmployeexWrapper = Wrappers.lambdaUpdate(IaEmployeex.class);
            iaEmployeexWrapper.set(IaEmployeex::getPersonID, personid).eq(IaEmployeex::getEmployeeID, ieInvoicesBo.getEmployeeId());
            boolean update = Db.update(null, iaEmployeexWrapper);
        }


//        ieInvoicesBo.setEMPID(loginUser.getUserId());


        List<IeInvoicemBo> ieInvoicembos = BeanUtil.copyToList(param.getJSONObject("IeInvoicem").getJSONArray("insertRecords"), IeInvoicemBo.class);
        if (CollUtil.isNotEmpty(ieInvoicembos)) {
            ieInvoicemService.computeTotal(ieInvoicembos, Convert.toDouble(ieInvoicesBo.getExchRate()));
        }


        Boolean ieInvoicesadd = this.insertByBo(ieInvoicesBo);


        IeInvcontactinfoBo gongsi = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("B"), IeInvcontactinfoBo.class);
        gongsi.setControla("B");
        IeInvcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("C"), IeInvcontactinfoBo.class);
        kehu.setControla("C");

        List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos = BeanUtil.copyToList(param.getJSONObject("IeInvoiceAttach1").getJSONArray("insertRecords"), IeInvoiceAttach1Bo.class);


        // TODO 判断内外部用户 内部用户要添加单据号
        kehu.setInvoiceNo(ieInvoicesBo.getInvoiceNo());
        gongsi.setInvoiceNo(ieInvoicesBo.getInvoiceNo());

        CollUtil.map(ieInvoicembos, obj -> {
            obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
            return obj;
        }, false);
        if (CollUtil.isNotEmpty(ieInvoiceAttach1bos)) {
            CollUtil.map(ieInvoiceAttach1bos, obj -> {
                obj.setInvoiceno(ieInvoicesBo.getInvoiceNo());
                return obj;
            }, false);
        }

        ieInvoices1.setInvoiceNo(ieInvoicesBo.getInvoiceNo());
        // TODO 判断内外部用户 内部用户要添加单据号 end

//        Long continfoid = ieCmpytinfotService.getContinfoid();
        Integer intInvsid = Convert.toInt(ieInvoicesBo.getInvsid());
        kehu.setUniqueid(Long.valueOf(intInvsid));
//        kehu.setContInfoId(Convert.toInt(continfoid));
        gongsi.setUniqueid(Long.valueOf(intInvsid));
//        gongsi.setContInfoId(Convert.toInt(continfoid));


        CollUtil.map(ieInvoicembos, obj -> {
            obj.setUniqueid(Long.valueOf(intInvsid));
            return obj;
        }, false);
        CollUtil.map(ieInvoiceAttach1bos, obj -> {
            if (ObjectUtil.isNull(obj.getObjText())) {
                obj.setObjText("");
            }
            obj.setUniqueid(intInvsid);
            return obj;
        }, false);


        //添加联系方式
        ArrayList<IeInvcontactinfoBo> ieInvcontactinfoBos = CollUtil.newArrayList(kehu, gongsi);
        ieInvcontactinfoService.insertBatch(ieInvcontactinfoBos);

        //添加扩展数据
        BigDecimal insuramount = NumberUtil.mul(ieInvoicesBo.getTotalPrice(), NumberUtil.add(1.00, NumberUtil.div(ieInvoices1.getInsurPlus(), 100.00)));
        ieInvoices1.setInsurAmount(insuramount);
        ieInvoices1.setUniqueid(intInvsid);
        ieInvoices1Service.insertByBo(ieInvoices1);


        //添加打印单据信息
        if (CollUtil.isNotEmpty(ieInvoiceAttach1bos)) {
            ieInvoiceAttach1Service.insertBatch(ieInvoiceAttach1bos);
        }


        //添加商品明细
        if (CollUtil.isNotEmpty(ieInvoicembos)) {
            ieInvoicemService.insertBatch(ieInvoicembos);
        }


        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(ieInvoicesBo.getInvsid());
                obj.setObjno(ieInvoicesBo.getInvoiceNo());
//                obj.setObjectno("SD01");
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        return ieInvoicesBo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {

        IeInvoicesBo ieInvoicesBo = BeanUtil.toBean(param.get("IeInvoices"), IeInvoicesBo.class);
        this.checkBfSave(param);
        //验证审批状态是否可以进行编辑 分为当前单据状态和对应结算单的状态
        IeInvoices oldieInvoices = baseMapper.selectOne(new LambdaQueryWrapper<>(IeInvoices.class).eq(IeInvoices::getInvsid, ieInvoicesBo.getInvsid()));
        CommTools.clearStrBlankone(oldieInvoices);
        commFuncService.checkEditByAuditstatus(oldieInvoices.getAUDITSTATU());
        this.checkJiesuanauditstatus(oldieInvoices.getInvoiceNo());

        //报关资料更新
        IeInvoices1Bo ieInvoices1bo = BeanUtil.toBean(param.get("IeInvoices1"), IeInvoices1Bo.class);
        IeInvoices1Vo oldieInvoices1Vo = ieInvoices1Service.queryByNo(oldieInvoices.getInvoiceNo());
        CommTools.clearStrBlankone(oldieInvoices1Vo);
        if (StrUtil.isNotBlank(ieInvoices1bo.getRefranceNo()) && !StrUtil.equals(ieInvoices1bo.getRefranceNo(), oldieInvoices1Vo.getRefranceNo())) {
            LambdaQueryWrapper<IeInvoices1> lqwcheck = Wrappers.lambdaQuery(IeInvoices1.class);
            lqwcheck.eq(IeInvoices1::getRefranceNo, ieInvoices1bo.getRefranceNo());
            lqwcheck.ne(IeInvoices1::getInvoiceNo, ieInvoices1bo.getInvoiceNo());
            long count = Db.count(lqwcheck);
            if (count >= 1) {
                throw new ServiceException("数据库存在重复报关单号");
            }
        }



//        ValidatorUtils.validate(ieInvoices1Bo, EditGroup.class);
        ieInvoices1bo.setUniqueid(ieInvoicesBo.getInvsid().intValue());
        IeInvoices1 bean1 = BeanUtil.toBean(ieInvoices1bo, IeInvoices1.class);
        ieInvoices1Service.update(bean1);

        //更新联系信息
        IeInvcontactinfoBo kehu = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("C"), IeInvcontactinfoBo.class);
        IeInvcontactinfoBo gongsi = BeanUtil.toBean(param.getJSONObject("IeInvcontactinfo").getJSONObject("B"), IeInvcontactinfoBo.class);

        ArrayList<IeInvcontactinfo> ieInvcontactinfos = CollUtil.newArrayList(BeanUtil.toBean(kehu, IeInvcontactinfo.class), BeanUtil.toBean(gongsi, IeInvcontactinfo.class));

        ieInvcontactinfoService.updateList(ieInvcontactinfos);
        ieInvoiceAttach1Service.edit(param, ieInvoicesBo);
        ieInvoicemService.edit(param, ieInvoicesBo, oldieInvoices);
        //附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(ieInvoicesBo.getInvsid());
                obj.setObjno(ieInvoicesBo.getInvoiceNo());
                obj.setObjectno("SD01");
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }


        LambdaUpdateWrapper<IaEmployeex> iaEmployeexWrapper = Wrappers.lambdaUpdate(IaEmployeex.class);
        iaEmployeexWrapper.set(IaEmployeex::getPersonID, param.getJSONObject("IeInvoices").getStr("personid")).eq(IaEmployeex::getEmployeeID, ieInvoicesBo.getEmployeeId());

        Db.update(null, iaEmployeexWrapper);

        IeInvoices ieInvoices = BeanUtil.toBean(ieInvoicesBo, IeInvoices.class);
        ieInvoices.setShipVia(ieInvoicesBo.getShipVia());
        int update = this.update(ieInvoices);

        //如果 押汇 是N的情况下，需要将押汇天数设置为null
        if ("N".equals(ieInvoices.getNegotiationFlag())) {
            LambdaUpdateWrapper<IeInvoices> luw = Wrappers.lambdaUpdate(IeInvoices.class);
            luw.set(IeInvoices::getRefNoTitle3, null);
            luw.eq(IeInvoices::getInvsid, ieInvoices.getInvsid());
            baseMapper.update(luw);
        }
        //如果 代班 是否的情况下，需要将代班人设置为null
        if ("0".equals(ieInvoices.getAgentflag()) || ObjectUtil.isEmpty(ieInvoices.getAgentflag())) {
            LambdaUpdateWrapper<IeInvoices> luw = Wrappers.lambdaUpdate(IeInvoices.class);
            luw.set(IeInvoices::getAgentid, null);
            if (ObjectUtil.isEmpty(ieInvoices.getAgentflag())){
                luw.set(IeInvoices::getAgentflag, null);
            }
            luw.eq(IeInvoices::getInvsid, ieInvoices.getInvsid());
            baseMapper.update(luw);
        }


        return 1;
    }

    @Override
    public int update(IeInvoices bo) {
        UpdateWrapper<IeInvoices> qw = new UpdateWrapper<>();
        qw.eq("invsid", bo.getInvsid());
        IeInvoices clone = ObjectUtil.clone(bo);
        clone.setInvsid(null);
        //金额大写
        String codebizhong = "U.S. DOLLARS";
        if (clone.getCurrencyCode() != null) {
            AcctCurrencycodeVo acctCurrencycodeVo = acctCurrencycodeService.queryById(clone.getCurrencyCode());
            codebizhong = acctCurrencycodeVo.getCurrencynameE();
        }
        if (clone.getTotalPrice() != null && clone.getTotalPrice() > 0) {
            String aw = StrUtil.format("SAY {} {} ONLY", NumberToWordsConverter.convert(Convert.toDouble(clone.getTotalPrice())), codebizhong);
            clone.setTotalAmountW(aw);
        }
        return baseMapper.update(clone, qw);
    }

    /**
     * 判断结算单状态
     *
     * @param invoiceno
     * @return
     */
    @Override
    public boolean checkJiesuanauditstatus(String invoiceno) {

        QueryWrapper<IeJiesuanS> qw = new QueryWrapper<>();
        qw.eq("invoiceno", invoiceno);
        IeJiesuanS ieJiesuanS = ieJiesuanSService.selectOne(qw);
        CommTools.clearStrBlankone(ieJiesuanS);
        if (ObjectUtil.isNotEmpty(ieJiesuanS)) {
            String[] list = {"Y", "Y1", "Y2", "S", "S1", "UP", "U1"};
            int i = ArrayUtil.indexOf(list, ieJiesuanS.getAuditstatus());
            if (i >= 0) {
                throw new ServiceException("单据已经结算,无法编辑");
            }
        }

        return false;

    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
//    @DSTransactional
    public int remove(String[] invoiceNos, Long userId) {

        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery(IeInvoices.class);
        lqw.in(IeInvoices::getInvoiceNo, invoiceNos);
        List<IeInvoices> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                IeInvoices ieInvoices = list.get(i);
                CommTools.clearStrBlankone(ieInvoices);
                if (ObjectUtil.notEqual(ieInvoices.getEMPID(),userId)) {
                    throw new ServiceException("不能删除他人的单据");
                }
                if (ObjectUtil.notEqual(ieInvoices.getAUDITSTATU(),"D")){
                    throw new ServiceException(ieInvoices.getInvoiceNo()+"该出口单证不可删除");
                }
            }


        }else{
            throw new ServiceException("没有找到对应的单据");
        }


        ieInvoices1Service.removeallByinvoiceNos(invoiceNos);
        ieInvoicemService.removeallByinvoiceNos(invoiceNos);
        ieInvcontactinfoService.removeallByinvoiceNos(invoiceNos);
        ieInvoiceAttach1Service.removeallByinvoiceNos(invoiceNos);

        ieFilesuploadService.removeallByinvoiceNos(invoiceNos);

        return this.removeallByinvoiceNos(invoiceNos);
    }

    @Override
    public int removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoices> qw = new QueryWrapper<>();
        qw.in("InvoiceNo", Convert.toList(invoiceNos));
        return baseMapper.delete(qw);
    }

    /**
     * 通过拼接条件查询·从 视图中获取列表
     *
     * @return
     */
    @Override
    public List<IeInvoicesVo> getvInvoiceList(Integer userid, IeInvoicesBo bo, PageQuery pageQuery) {

        String objectno = "SD01";
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, userid, "v_ie_invoices.EmployeeId", "v_ie_invoices.EMPID");
        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String field = "v_ie_invoices.*,IE_INVOICES1.RefranceNo,IE_INVOICES1.TransTool,IE_INVOICES1.sbdate,IE_INVOICES1.ExportDate";

        String whereOr = StrUtil.replace(StrUtil.format("{} AND {}", StrUtil.trim(IniQuerySyntax1), sd01), "IE_INVOICES", "v_ie_invoices");

        LambdaQueryWrapper<IeInvoices> ieInvoicesLambdaQueryWrapper = buildQueryWrapper(bo);


        List<IeInvoicesVo> ieInvoicesVos = baseMapper.getvInvoiceList(field, whereOr, pageQuery.build(), ieInvoicesLambdaQueryWrapper);


        return ieInvoicesVos;
    }

    /**
     * 提交审批
     *
     * @param spf
     * @param userId
     * @return
     */
    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {
        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg =hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0){
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2){
            //更新ie_invoices表 直接更新ie_invoices表
            auditstatus = "Y2";

            LambdaUpdateWrapper<IeInvoices> upw = Wrappers.lambdaUpdate(IeInvoices.class);
            upw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
            upw.set(IeInvoices::getAUDITSTATU, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<IeInvoices> upw = Wrappers.lambdaUpdate(IeInvoices.class);
            upw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
            upw.set(IeInvoices::getAUDITSTATU, auditstatus);
            return Db.update(upw);
        }

       return false;

    }

    @Override
    public String getCMMSNSIGN2Info(Integer employeeid, String invoiceNo, String invoiceDate) {
        return baseMapper.getCMMSNSIGN2Info(employeeid, invoiceNo, invoiceDate);
    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        IeInvoicesVo ieInvoicesVo = baseMapper.selectVoOne(new LambdaQueryWrapper<IeInvoices>().eq(IeInvoices::getInvoiceNo, spf.getObjno()));

        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(ieInvoicesVo.getAUDITSTATU(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }


        //更新ie_invoices表
//        LambdaUpdateWrapper<IeInvoices> upw = Wrappers.lambdaUpdate(IeInvoices.class);
//        upw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
//        upw.set(IeInvoices::getAUDITSTATU, "UN");
//        Db.update(upw);
        return true;
    }

    /**
     * 预录入单证交接
     */
    @Override
    public void dzjiaojie(List<VInvoicesJdBo> vInvoicesJdBos) {
//        ArrayList<IeInvoices> jds = CollUtil.newArrayList();
        // 循环

        for (VInvoicesJdBo vInvoicesJdBo : vInvoicesJdBos) {
            LambdaUpdateWrapper<IeInvoices> luw = Wrappers.lambdaUpdate(IeInvoices.class);
            IeInvoices temp = new IeInvoices();
            if ("1".equals(Convert.toStr(vInvoicesJdBo.getIsInvTakeOver()))) {
                // 这里设置为交接状态
                temp.setIsInvTakeOver("1");
                luw.set(IeInvoices::getInvTakeOverDate, DateUtil.date());
                luw.set(IeInvoices::getInvTakeOverMan, Convert.toLong(vInvoicesJdBo.getInvTakeOverMan()));


            } else {
                // 原单据是已交接的，这里设置为未交接状态
                temp.setIsInvTakeOver("0");
                luw.set(IeInvoices::getInvTakeOverDate, null);
                luw.set(IeInvoices::getInvTakeOverMan, null);
            }
//            temp.setInvoiceNo(vInvoicesJdBo.getInvoiceNo());
//            temp.setInvsid(vInvoicesJdBo.getInvsid());
            luw.eq(IeInvoices::getInvsid, vInvoicesJdBo.getInvsid());
            baseMapper.update(temp, luw);
//            jds.add(temp);

        }

//        baseMapper.updateBatchById(jds);


    }

    @Override
    public void cwjiaojie(List<VInvoicesJdBo> vInvoicesJdBos) {
        for (VInvoicesJdBo vInvoicesJdBo : vInvoicesJdBos) {
            LambdaUpdateWrapper<IeInvoices> luw = Wrappers.lambdaUpdate(IeInvoices.class);
            IeInvoices temp = new IeInvoices();
            if ("1".equals(Convert.toStr(vInvoicesJdBo.getIsFinTakeOver()))) {
                // 这里设置为交接状态
//                temp.setIsInvTakeOver("1");
                luw.set(IeInvoices::getIsFinTakeOver, "1");
                luw.set(IeInvoices::getFinTakeOverDate, DateUtil.date());
                luw.set(IeInvoices::getFinTakeOverMan, Convert.toLong(vInvoicesJdBo.getFinTakeOverMan()));


            } else {
                // 原单据是已交接的，这里设置为未交接状态
                luw.set(IeInvoices::getIsFinTakeOver, "0");
                luw.set(IeInvoices::getFinTakeOverDate, null);
                luw.set(IeInvoices::getFinTakeOverMan, null);
            }
            luw.eq(IeInvoices::getInvsid, vInvoicesJdBo.getInvsid());
            baseMapper.update(temp, luw);

        }

    }

    /**
     * 统一跟新商品的美元价格
     *
     * @param param
     * @return
     */
    @Override
    public int updateInvoiceMPrice(JSONObject param) {
        return ieInvoicemService.updateInvoiceMPrice(param);
    }

    /**
     * 匹配分析报关单
     *
     * @param param
     */
    @Override
    public void pipeifenxi(JSONObject param) {
        String invoiceNo = param.getStr("invoiceNo");
        if (ObjectUtil.isEmpty(invoiceNo)) {
            throw new ServiceException("缺少出口发票号！");
        }
        //1、从报关单表获取统一编号和报关单号
        DecHead decHead = baseMapper.getBoguandan(invoiceNo);
        if (ObjectUtil.isEmpty(decHead)) {
            throw new ServiceException("请先匹配好发票！");
        }
//        2、调用存储过程进行匹配分析  exec p_match_bgd ’字符串参数', 0, 0, 0, ''
//字符串参数组成：
//'id=报关单号;mode=1;invno=出口发票号;confirm=2'
        String str = StrUtil.format("id={};mode=1;invno={};confirm=2", decHead.getEntryId(), invoiceNo);

        List<HashMap<String,Object>> match = baseMapper.pMatchBgd(str);
        HashMap<String, Object> res = match.get(0);

        //查看返回的内容
        LambdaUpdateWrapper<IeInvoices> luw = Wrappers.lambdaUpdate(IeInvoices.class);
        luw.eq(IeInvoices::getInvoiceNo, invoiceNo);
        luw.set(IeInvoices::getMatchflag, res.get("flag"));
        int update = baseMapper.update(luw);
//        System.out.println(update);
    }
    /**
     * 查询出口单证制作列表，用当前登陆人作为单证员来搜索
     */
    @Override
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery();
        lqw.eq(StrUtil.isNotBlank(bo.getInvoiceNo()), IeInvoices::getInvoiceNo, bo.getInvoiceNo());
        lqw.eq(StrUtil.isNotBlank(bo.getCoNameE()), IeInvoices::getCoNameE, bo.getCoNameE());
        lqw.ge(bo.getInvoiceDate() != null, IeInvoices::getInvoiceDate, bo.getInvoiceDate());
        lqw.eq(bo.getEmployeeId() != null, IeInvoices::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getAUDITSTATU() != null, IeInvoices::getAUDITSTATU, bo.getAUDITSTATU());
        lqw.eq(bo.getSTATUS() != null, IeInvoices::getSTATUS, bo.getSTATUS());
        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        if (LoginHelper.isSuperAdmin() || userId == null) {
            userId = 1988L;
        }

        Page<VIeInvoicesVo> invoList = baseMapper.getInvoList(lqw, pageQuery.build(), userId);
        CommTools.clearStrBlank(invoList.getRecords());
        return TableDataInfo.build(invoList);
    }
}
