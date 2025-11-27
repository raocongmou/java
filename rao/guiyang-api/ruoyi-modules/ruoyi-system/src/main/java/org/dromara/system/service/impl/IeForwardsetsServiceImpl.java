package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.IeForwardsetsBo;
import org.dromara.system.domain.vo.IeForwardsetsVo;
import org.dromara.system.domain.vo.IeInvoicesVo;
import org.dromara.system.mapper.IeForwardsetsMapper;
import org.dromara.system.mapper.IePaymentmMapper;
import org.dromara.system.mapper.IePaymentsMapper;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.IIeForwardsetsService;
import org.dromara.system.tools.CommTools;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 远期结汇Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-20
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeForwardsetsServiceImpl extends ServiceImpl<IeForwardsetsMapper, IeForwardsets> implements IIeForwardsetsService {

    private final IeForwardsetsMapper baseMapper;


    private final IePaymentsMapper iePaymentsMapper;

    private final IePaymentmMapper iePaymentmMapper;


    @Autowired
    private final IIeFileprocessService ieFileprocessService;

    private final HrEmployeexServiceImpl hrEmployeexServiceImpl;


    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");





    @Autowired
    private final CommFuncServiceImpl commFuncService;


    /**
     * 查询远期结汇
     *
     * @param pkid 主键
     * @return 远期结汇
     */
    @Override
    public IeForwardsetsVo queryById(Long pkid) {
        return baseMapper.selectVoByPkid(pkid);
    }

    /**
     * 分页查询远期结汇列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 远期结汇分页列表
     */
    @Override
    public TableDataInfo<IeForwardsetsVo> queryPageList(IeForwardsetsBo bo, PageQuery pageQuery) {
        String objectno = "SU02";
        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        String sd01 = commFuncService.getDatashareSyntax(objectno, Integer.parseInt(userId.toString()), "t.employeeid", "t.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        if(StringUtils.isNotBlank(sd01)){
            String replace = sd01.replace("ie_financ_managements", "t");
            bo.setSd01(replace);
        }
        if (StringUtils.isNotBlank(iniQuerySyntax1)){
            bo.setIniQuerySyntax1(iniQuerySyntax1);
        }
        LambdaQueryWrapper<IeForwardsets> lqw = buildQueryWrapper(bo);
        Page<IeForwardsetsVo> result = baseMapper.queryPageList(lqw, pageQuery.build());
        List<IeForwardsetsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的远期结汇列表
     *
     * @param bo 查询条件
     * @return 远期结汇列表
     */
    @Override
    public List<IeForwardsetsVo> queryList(IeForwardsetsBo bo) {
        LambdaQueryWrapper<IeForwardsets> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeForwardsets> buildQueryWrapper(IeForwardsetsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeForwardsets> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeForwardsets::getPkid, bo.getPkid());
        lqw.like(StringUtils.isNotBlank(bo.getDocno()), IeForwardsets::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getSetstatus()), IeForwardsets::getSetstatus, bo.getSetstatus());
        lqw.in(CollectionUtil.isNotEmpty(bo.getSetstatusList()), IeForwardsets::getSetstatus, bo.getSetstatusList());
        lqw.in(ObjectUtil.isNotEmpty(params.get("AUDITSTATUArr")), IeForwardsets::getAuditstatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));
        lqw.eq(bo.getAuditstatus() != null, IeForwardsets::getAuditstatus, bo.getAuditstatus());
        lqw.in(ObjectUtil.isNotEmpty(params.get("setstatus")), IeForwardsets::getSetstatus, params.get("setstatus"));
        lqw.in(CollectionUtil.isNotEmpty(bo.getAuditstatusList()), IeForwardsets::getAuditstatus, bo.getAuditstatusList());
        lqw.eq(bo.getLockdate() != null, IeForwardsets::getLockdate, bo.getLockdate());
        lqw.eq(StringUtils.isNotBlank(bo.getLockcurrencycode()), IeForwardsets::getLockcurrencycode, bo.getLockcurrencycode());
        lqw.eq(bo.getLockamount() != null, IeForwardsets::getLockamount, bo.getLockamount());
        lqw.eq(bo.getLockexchrate() != null, IeForwardsets::getLockexchrate, bo.getLockexchrate());
        lqw.eq(bo.getMarginrate() != null, IeForwardsets::getMarginrate, bo.getMarginrate());
        lqw.eq(bo.getMarginamount() != null, IeForwardsets::getMarginamount, bo.getMarginamount());
        lqw.eq(StringUtils.isNotBlank(bo.getSettype()), IeForwardsets::getSettype, bo.getSettype());
        // beginSdate
        lqw.between(params.get("beginSdate") != null && params.get("endSdate") != null, IeForwardsets::getSdate, params.get("beginSdate"), params.get("endSdate"));
        // beginEdate
        lqw.between(params.get("beginEdate") != null && params.get("endEdate") != null, IeForwardsets::getEdate, params.get("beginEdate"), params.get("endEdate"));
        lqw.eq(StringUtils.isNotBlank(bo.getFartype()), IeForwardsets::getFartype, bo.getFartype());
        lqw.eq(bo.getPayamount() != null, IeForwardsets::getPayamount, bo.getPayamount());
        lqw.eq(bo.getMarginrelamt() != null, IeForwardsets::getMarginrelamt, bo.getMarginrelamt());
        lqw.eq(bo.getTeamid() != null, IeForwardsets::getTeamid, bo.getTeamid());
        lqw.apply(bo.getDeptTeam() != null && bo.getDeptTeam().length()>0,"e.dept_team = '"+bo.getDeptTeam()+"'");
        lqw.apply(bo.getDeptid() != null,"t.deptid="+bo.getDeptid());
        lqw.apply(bo.getEmployeeid() != null, "t.employeeid=" + bo.getEmployeeid());
        lqw.apply(bo.getEmpid() != null, "t.empid=" + bo.getEmpid());
        lqw.eq(bo.getEmpid() != null, IeForwardsets::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getEmployeeno()), IeForwardsets::getEmployeeno, bo.getEmployeeno());
        lqw.between(params.get("beginDocdate") != null && params.get("endDocdate") != null, IeForwardsets::getDocdate, params.get("beginDocdate"), params.get("endDocdate"));
        lqw.apply(bo.getSd01() != null,bo.getSd01());
        lqw.apply(bo.getIniQuerySyntax1() != null,"("+bo.getIniQuerySyntax1()+")");
        lqw.between(bo.getBeginLockamount() != null && bo.getEndLockamount() != null, IeForwardsets::getLockamount, bo.getBeginLockamount(), bo.getEndLockamount());
        lqw.between(bo.getBeginMarginamount() != null && bo.getEndMarginamount() != null, IeForwardsets::getMarginamount, bo.getBeginMarginamount(), bo.getEndMarginamount());
        return lqw;
    }

    /**
     * 新增远期结汇
     *
     * @param bo 远期结汇
     * @return 是否新增成功
     */
    @Override
    public Map<String,Object> insertByBo(IeForwardsetsBo bo) {
        Map<String,Object> result = new HashMap<>();
        IeForwardsets add = MapstructUtils.convert(bo, IeForwardsets.class);
        validEntityBeforeSave(add);
        Object nextObjno = commFuncService.getNextObjno("SU02", "");
        add.setDocno(nextObjno.toString());
         baseMapper.insertVo(add);
        result.put("pkid",add.getPkid());
        result.put("docno",add.getDocno());
        return result;
    }

    /**
     * 修改远期结汇
     *
     * @param bo 远期结汇
     * @return 是否修改成功
     */
    @Override
    public Map<String,Object> updateByBo(IeForwardsetsBo bo) {
        Map<String,Object> result = new HashMap<>();
        IeForwardsets update = MapstructUtils.convert(bo, IeForwardsets.class);
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        result.put("pkid",update.getPkid());
        result.put("docno",update.getDocno());
        return result;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeForwardsets entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除远期结汇信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeForwardsetsBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeForwardsetsBo> IeForwardsetsBos) {
        List<IeForwardsets> IeForwardsetss = BeanUtil.copyToList(IeForwardsetsBos, IeForwardsets.class);
        return baseMapper.saveBatchCom(IeForwardsetss);
    }

    @Override
    @Transactional
    public Boolean payment(Long pkid) {
        IeForwardsetsVo ieForwardsetsVo = baseMapper.selectVoById(pkid);
        // 判断是否是审批同意
        Preconditions.checkArgument(ieForwardsetsVo.getAuditstatus().equals("Y"), "该远期结汇单还未审批同意，请审批");
        Preconditions.checkArgument(ieForwardsetsVo.getFartype().equals("N"), "该远期结汇的远结类型不是未收汇，不能生成付款单");

        LambdaQueryWrapper<IePayments> lqw = new LambdaQueryWrapper<>();
        lqw.eq(IePayments::getDocId, ieForwardsetsVo.getPkid());
        lqw.eq(IePayments::getDocNo, ieForwardsetsVo.getDocno());
        lqw.eq(IePayments::getRcvCoName, "锁汇保证金");
        lqw.ge(IePayments::getDueAmount, 0);
        IePayments payments1 = iePaymentsMapper.selectOne(lqw);
        if (ObjectUtil.isNotEmpty(payments1)) {
            // 判断是否存在锁汇保证金的付款单，若存在则删除。
            iePaymentsMapper.deleteById(payments1.getPayNo());
        }

        IePayments payments = getIePayments(ieForwardsetsVo);
        iePaymentsMapper.insert(payments);
        // 付款单子表插入数据
        IePaymentm iePaymentm = getIePaymentm(payments, ieForwardsetsVo);
        return iePaymentmMapper.insert(iePaymentm) > 0;
    }


    private IePaymentm getIePaymentm(IePayments payments, IeForwardsetsVo ieForwardsetsVo) {
        IePaymentm iePaymentm = new IePaymentm();
        iePaymentm.setPayNo(payments.getPayNo());
        iePaymentm.setAcctCode("0");
        iePaymentm.setPayItem("其他");
        iePaymentm.setPayType("1");
        iePaymentm.setDeptId(payments.getDeptId());
        iePaymentm.setModDate(payments.getBillDate());
        iePaymentm.setDueSum(ieForwardsetsVo.getMarginamount());
        iePaymentm.setEmployeeId(ieForwardsetsVo.getEmployeeid());
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {

            loginUser.setEmployeeid(1988L);
        }
        iePaymentm.setEmpId(loginUser.getEmployeeid());
        return iePaymentm;
    }


    /**
     *
     * @param ieForwardsetsVo
     * @return
     */
    private IePayments getIePayments(IeForwardsetsVo ieForwardsetsVo) {
        // 付款单表插入数据
       /* DuePayDate --和BillDate一样给值  已给 入库时间
         ObjectNo--默认：other   已给
        PayType--默认：一般付款   默认值成本支出
        PayMode--默认：电汇      已给
        CurrencyCode--错了，应该是默认RMB   取远期结汇单值
        ExchRate--错了，应该是1.00000000   取远期结汇单值
        DueAmountS--错了，应该是DueAmount*ExchRate   已给
        person--取当前登录人      personId 给当前登录人
        AuditStatus--默认：未申请审批  已给
        DeptID--部门编码没有取到    已给
        Cotype--默认:O   已给
        CompanyNo--默认NULL   默认 其他
        conamejc--取远期结汇上的公司简称   已给
        Accmen--默认NULL   已给
        paystatus--默认OA   已给
        teamid--没有取到值，应该是取对应远期结汇单据上的团队ID  已给
        employeeno--取对应远期结汇单据上的合作方ID   已给业务员id
        empid1--应该是取合作方对应的单证员      已给制单人id
        payfrom--setno为空是P，不为空是S   已给*/
        IePayments payments = new IePayments();
        Object fk = commFuncService.getNextObjno("PM09", "");
        payments.setPayNo(fk.toString());
        payments.setPayFrom("P");
        payments.setObjectNo("OTHER");
        //D : 未申请审批
        payments.setAuditStatus("D");
        payments.setRcvCoName("锁汇保证金");
        String remark = sdf.format(ieForwardsetsVo.getLockdate()) + "-" + sdf.format(ieForwardsetsVo.getEdate()) + "锁汇" + ieForwardsetsVo.getLockcurrencycode() + ieForwardsetsVo.getLockamount()
            + "  远期汇率" + ieForwardsetsVo.getLockexchrate() + "  锁汇保证金" + ieForwardsetsVo.getMarginamount() + "元";
        payments.setDueAmount(ieForwardsetsVo.getMarginamount());
        payments.setRemark(remark);
        payments.setPayType("一般付款");
        payments.setPayMode("电汇");
        payments.setDocId(ieForwardsetsVo.getPkid());
        //获取制单人id
        payments.setPersonId(ieForwardsetsVo.getEmpid());
        payments.setDocNo(ieForwardsetsVo.getDocno());
        //日期
        Date date = DateUtils.getNowDate();
        payments.setBillDate(date);
        payments.setDuePayDate(date);
        //汇率
        payments.setExchRate(new BigDecimal(1.000000));
        payments.setCurrencyCode("RMB");

        //制单人id
        payments.setEmployeeId(ieForwardsetsVo.getEmployeeid());
        payments.setEmployeeNo(ieForwardsetsVo.getEmployeeno());
        //单证员id
        HrEmployeex hrEmployeex = hrEmployeexServiceImpl.getById(ieForwardsetsVo.getEmployeeid());
        if(hrEmployeex != null && hrEmployeex.getStrength() != null) {
            payments.setEmpid1(Long.valueOf(hrEmployeex.getStrength()));
        }
        //合作方级别
        if(hrEmployeex != null && hrEmployeex.getFirstname() != null) {
            payments.setBankListNo(hrEmployeex.getFirstname());
        }
        //公司简称
        payments.setCoNameJc(ieForwardsetsVo.getRefno1());
        payments.setDeptId(ieForwardsetsVo.getDeptid());

        payments.setDueAmountS(payments.getDueAmount().multiply(payments.getExchRate()));
        payments.setPayStatus("0A");
        payments.setCoType("O");
        payments.setTeamId(ieForwardsetsVo.getTeamid());
        return payments;
    }

    @Override
    @Transactional
    public Boolean termination(Long pkid) {
        IeForwardsetsVo ieForwardsetsVo = baseMapper.selectVoById(pkid);
        Preconditions.checkArgument(ieForwardsetsVo.getAuditstatus().equals("Y"), "该远期结汇单还未审批同意，请审批");
        Preconditions.checkArgument(ieForwardsetsVo.getSetstatus().equals("UD") || ieForwardsetsVo.getSetstatus().equals("PD"), "该远期结汇的交割状态不是未交割或部分交割，不能终止");
        //查询是否生成过付款单
        LambdaQueryWrapper<IePayments> lqw = new LambdaQueryWrapper<>();
        lqw.eq(IePayments::getDocId, ieForwardsetsVo.getPkid());
        lqw.eq(IePayments::getDocNo, ieForwardsetsVo.getDocno());
        IePayments payments1 = iePaymentsMapper.selectOne(lqw);
        if (ObjectUtil.isNotEmpty(payments1)) {
            // 付款单表插入数据
            addPayments(ieForwardsetsVo);
        }
        IeForwardsets ieForwardsets = new IeForwardsets();
        ieForwardsets.setPkid(ieForwardsetsVo.getPkid());
        ieForwardsets.setSetstatus("TD");
        return baseMapper.updateById(ieForwardsets) > 0;
    }

    private void addPayments(IeForwardsetsVo ieForwardsetsVo) {
        IePayments payments = new IePayments();
        Object fk = commFuncService.getNextObjno("PM09", "");
        payments.setPayNo(fk.toString());
        payments.setPayFrom("Z");
        payments.setObjectNo("OTHER");
        payments.setRcvCoName("锁汇保证金");
        payments.setPayMode("电汇");
        //汇率
        payments.setExchRate(new BigDecimal(1.000000));
        payments.setCurrencyCode("RMB");
        String remark = "终止锁汇" + ieForwardsetsVo.getLockcurrencycode() + ieForwardsetsVo.getLockamount().subtract(ieForwardsetsVo.getPayamount() ==null?
            new BigDecimal(0): ieForwardsetsVo.getPayamount()) + "  " + ieForwardsetsVo.getLockexchrate() + "  合计"
            + ieForwardsetsVo.getLockamount() + sdf.format(ieForwardsetsVo.getEdate()) + "到期";
        payments.setRemark(remark);
        //BigDecimal dueAmount = ieForwardsetsVo.getLockamount().subtract(ieForwardsetsVo.getPayamount()==null?new BigDecimal(0):ieForwardsetsVo.getPayamount());
        //保证金金额
        if(ieForwardsetsVo.getMarginamount() != null) {
            payments.setDueAmount(BigDecimal.ZERO.subtract(ieForwardsetsVo.getMarginamount()));
        }else{
            payments.setDueAmount(BigDecimal.ZERO);
        }
        payments.setDueAmountS(payments.getDueAmount().multiply(payments.getExchRate()));


        //payments.setCompanyNo("其他");
        payments.setPayFrom("Z");

        payments.setPayType("一般付款");
        payments.setDocId(ieForwardsetsVo.getPkid());
        payments.setDocNo(ieForwardsetsVo.getDocno());
        Date date = DateUtils.getNowDate();
        payments.setBillDate(date);
        payments.setDuePayDate(date);
        //审批日志不应该有值
        //payments.setAuditDate(date);

        //获取制单人id
        payments.setPersonId(ieForwardsetsVo.getEmpid());
        payments.setEmployeeId(ieForwardsetsVo.getEmployeeid());
        payments.setEmployeeNo(ieForwardsetsVo.getEmployeeno());
        //单证员id
        HrEmployeex hrEmployeex = hrEmployeexServiceImpl.getById(ieForwardsetsVo.getEmployeeid());
        if(hrEmployeex != null && hrEmployeex.getStrength() != null) {
            payments.setEmpid1(Long.valueOf(hrEmployeex.getStrength()));
        }
        //合作方级别
        if(hrEmployeex != null && hrEmployeex.getFirstname() != null) {
            payments.setBankListNo(hrEmployeex.getFirstname());
        }
        //审批状态AuditStatus应该=未申请审批D
        payments.setAuditStatus("D");
        payments.setPayStatus("0A");
        payments.setCoType("O");
        payments.setAccMen(0);

        payments.setTeamId(ieForwardsetsVo.getTeamid());
        payments.setDeptId(ieForwardsetsVo.getDeptid());

        payments.setCoNameJc(ieForwardsetsVo.getRefno1());
        iePaymentsMapper.insert(payments);


        // 付款单子表插入数据
        IePaymentm iePaymentm = new IePaymentm();
        iePaymentm.setPayNo(payments.getPayNo());
        iePaymentm.setAcctCode("0");
        iePaymentm.setModDate(payments.getBillDate());
        iePaymentm.setPayItem("其他");
        iePaymentm.setPayType("1");
        iePaymentm.setDueSum(payments.getDueAmount());
        iePaymentm.setEmployeeId(ieForwardsetsVo.getEmployeeid());
        iePaymentm.setDeptId(ieForwardsetsVo.getDeptid());
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {

            loginUser.setEmployeeid(1988L);
        }
        iePaymentm.setEmpId(loginUser.getEmployeeid());
        iePaymentmMapper.insert(iePaymentm);
    }


    public static BigDecimal calculateDifference(BigDecimal amount1, BigDecimal amount2) {
        // 检查参数是否为 null
        if (amount1 == null || amount2 == null) {
            throw new IllegalArgumentException("金额参数不能为 null");
        }

        // 计算差值: amount1 - amount2
        return amount1.subtract(amount2);
    }

    @Override
    public TableDataInfo<IeForwardsetsVo> getIeForwardsetsList(Integer userid, IeForwardsetsBo bo, PageQuery pageQuery) {
        String objectno = "SU02";
        String sd01 = commFuncService.getDatashareSyntax(objectno, userid, "ie_forwardsets.employeeid", "ie_forwardsets.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        if(StringUtils.isNotBlank(sd01)){
            String replace = sd01.replace("ie_forwardsets", "t");
            bo.setSd01(replace);
        }
        if (StringUtils.isNotBlank(iniQuerySyntax1)){
            bo.setIniQuerySyntax1(iniQuerySyntax1);
        }
        LambdaQueryWrapper<IeForwardsets> lqw = buildQueryWrapper(bo);
        Page<IeForwardsetsVo> result = baseMapper.queryPageList(lqw, pageQuery.build());
        List<IeForwardsetsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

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

            LambdaUpdateWrapper<IeForwardsets> upw = Wrappers.lambdaUpdate(IeForwardsets.class);
            upw.eq(IeForwardsets::getPkid, spf.getObjid());
            upw.set(IeForwardsets::getAuditstatus, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<IeForwardsets> upw = Wrappers.lambdaUpdate(IeForwardsets.class);
            upw.eq(IeForwardsets::getPkid, spf.getObjid());
            upw.set(IeForwardsets::getAuditstatus, auditstatus);
            return Db.update(upw);
        }
        return false;
    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        IeForwardsetsVo ieForwardsetsVo = this.queryById(Long.valueOf(spf.getObjid()));
        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(ieForwardsetsVo.getAuditstatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }


        //更新ie_invoices表
//        LambdaUpdateWrapper<IeInvoices> upw = Wrappers.lambdaUpdate(IeInvoices.class);
//        upw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
//        upw.set(IeInvoices::getAUDITSTATU, "UN");
//        Db.update(upw);
        return true;
    }

}
