package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import org.dromara.common.core.utils.DateUtils;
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
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.mapper.IeFinancManagementsMapper;
import org.dromara.system.mapper.IePaymentmMapper;
import org.dromara.system.mapper.IePaymentsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeFinancManagementmBo;
import org.dromara.system.domain.vo.IeFinancManagementmVo;
import org.dromara.system.mapper.IeFinancManagementmMapper;
import org.dromara.system.service.IIeFinancManagementmService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 还款明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-24
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeFinancManagementmServiceImpl extends ServiceImpl<IeFinancManagementmMapper, IeFinancManagementm> implements IIeFinancManagementmService {

    private final IeFinancManagementmMapper baseMapper;


    private final IeFinancManagementsMapper ieFinancManagementsMapper;


    private final IePaymentsMapper iePaymentsMapper;


    private final IePaymentmMapper iePaymentmMapper;


    @Autowired
    private final CommFuncServiceImpl commFuncService;

    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");

    private final HrEmployeexServiceImpl hrEmployeexServiceImpl;






    /**
     * 查询还款明细
     *
     * @param pkid 主键
     * @return 还款明细
     */
    @Override
    public IeFinancManagementmVo queryById(Long pkid){
        IeFinancManagementmVo ieFinancManagementmVo = baseMapper.selectVoById(pkid);
        ieFinancManagementmVo.setPayamountInterest(ieFinancManagementmVo.getPayamount().add(ieFinancManagementmVo.getPayamtrest()));
        ieFinancManagementmVo.setIncomeFinancing(   ieFinancManagementmVo.getPayamtrest().subtract(ieFinancManagementmVo.getCostamt()));
        return ieFinancManagementmVo;
    }

    /**
     * 分页查询还款明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 还款明细分页列表
     */
    @Override
    public TableDataInfo<IeFinancManagementmVo> queryPageList(IeFinancManagementmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeFinancManagementm> lqw = buildQueryWrapper(bo);
        Page<IeFinancManagementmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeFinancManagementmVo> listre = result.getRecords();
        listre.forEach(item -> {
            item.setPayamountInterest(item.getPayamount().add(item.getPayamtrest()));
            item.setIncomeFinancing(item.getPayamtrest().subtract(item.getCostamt()));
        });
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的还款明细列表
     *
     * @param bo 查询条件
     * @return 还款明细列表
     */
    @Override
    public List<IeFinancManagementmVo> queryList(IeFinancManagementmBo bo) {
        LambdaQueryWrapper<IeFinancManagementm> lqw = buildQueryWrapper(bo);
        List<IeFinancManagementmVo> listre = baseMapper.selectVoList(lqw);
        listre.forEach(item -> {
            item.setPayamountInterest(item.getPayamount().add(item.getPayamtrest()));
            item.setIncomeFinancing(item.getPayamtrest().subtract(item.getCostamt()));
        });
        return listre;
    }

    private LambdaQueryWrapper<IeFinancManagementm> buildQueryWrapper(IeFinancManagementmBo bo) {
        LambdaQueryWrapper<IeFinancManagementm> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeFinancManagementm::getPkid, bo.getPkid());
        lqw.eq(bo.getFpkid() != null, IeFinancManagementm::getFpkid, bo.getFpkid());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), IeFinancManagementm::getDocno, bo.getDocno());
        lqw.eq(bo.getPaydate() != null, IeFinancManagementm::getPaydate, bo.getPaydate());
        lqw.eq(bo.getPayamount() != null, IeFinancManagementm::getPayamount, bo.getPayamount());
        lqw.eq(bo.getPayamtrest() != null, IeFinancManagementm::getPayamtrest, bo.getPayamtrest());
        lqw.eq(bo.getCostamt() != null, IeFinancManagementm::getCostamt, bo.getCostamt());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeFinancManagementm::getRemark, bo.getRemark());
        lqw.eq(bo.getPaysid() != null, IeFinancManagementm::getPaysid, bo.getPaysid());
        lqw.eq(StringUtils.isNotBlank(bo.getPayno()), IeFinancManagementm::getPayno, bo.getPayno());
        return lqw;
    }

    /**
     * 新增还款明细
     *
     * @param bo 还款明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeFinancManagementmBo bo) {
        IeFinancManagementm add = MapstructUtils.convert(bo, IeFinancManagementm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改还款明细
     *
     * @param bo 还款明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeFinancManagementmBo bo) {
        IeFinancManagementm update = MapstructUtils.convert(bo, IeFinancManagementm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeFinancManagementm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除还款明细信息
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
     * @param IeFinancManagementmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeFinancManagementmBo> IeFinancManagementmBos) {
        List<IeFinancManagementm> IeFinancManagementms = BeanUtil.copyToList(IeFinancManagementmBos, IeFinancManagementm.class);
        return baseMapper.saveBatchCom(IeFinancManagementms);
    }

    @Override
    public String paymentByPkid(Long pkid) {
        IeFinancManagementm ieFinancManagementm = baseMapper.selectById(pkid);
        if(ObjectUtil.isNotEmpty(ieFinancManagementm)){
            IeFinancManagements ieFinancManagements = ieFinancManagementsMapper.selectById(ieFinancManagementm.getFpkid());
            LambdaQueryWrapper<IeFinancManagementm> lqw = Wrappers.lambdaQuery();
            lqw.eq(IeFinancManagementm::getFpkid,ieFinancManagementm.getFpkid());
            List<IeFinancManagementmVo> ieFinancManagementmVos = baseMapper.selectVoList(lqw);
            BigDecimal totalPayamount = ieFinancManagementmVos.stream().map(IeFinancManagementmVo::getPayamount).reduce(BigDecimal.ZERO, BigDecimal::add);
            IePayments iePayments = new IePayments();
            Object nextObjno = commFuncService.getNextObjno("PM09", "");
            iePayments.setPayNo(nextObjno.toString());
            iePayments.setBillDate(DateUtils.getNowDate());
            iePayments.setDuePayDate(ieFinancManagementm.getPaydate());
            iePayments.setObjectNo("OTHER");
            iePayments.setPayType("一般付款");
            iePayments.setPayMode("电汇");
            String rcvCoName = "";
            if(totalPayamount.add(ieFinancManagementm.getPayamount()).compareTo(ieFinancManagements.getAmount1())<0){
                rcvCoName = "借款"+ieFinancManagements.getAmount1().setScale(2, BigDecimal.ROUND_HALF_UP)+" "+sdf.format(ieFinancManagements.getEnddate())+"到期 "+sdf.format(ieFinancManagementm.getPaydate())
                    +" 还款"+ieFinancManagementm.getPayamount().setScale(2, BigDecimal.ROUND_HALF_UP)+" 还款本加息"+(ieFinancManagementm.getPayamount().add(ieFinancManagementm.getPayamtrest())).setScale(2, BigDecimal.ROUND_HALF_UP);
            }else {
                rcvCoName = "借款"+ieFinancManagements.getAmount1().setScale(2, BigDecimal.ROUND_HALF_UP)+" "+sdf.format(ieFinancManagements.getEnddate())+"到期 "+sdf.format(ieFinancManagementm.getPaydate())
                    +" 还款"+ieFinancManagementm.getPayamount().setScale(2, BigDecimal.ROUND_HALF_UP)+" 还款本加息"+(ieFinancManagementm.getPayamount().add(ieFinancManagementm.getPayamtrest())).setScale(2, BigDecimal.ROUND_HALF_UP)+" 结清";
            }
            iePayments.setRcvCoName(rcvCoName);
            iePayments.setCurrencyCode("RMB");
            iePayments.setExchRate(new BigDecimal(1.00000000).setScale(8, BigDecimal.ROUND_HALF_UP));
            iePayments.setDueAmount(ieFinancManagementm.getPayamtrest());
            iePayments.setDueAmountS(ieFinancManagementm.getPayamtrest());
            // 计算两个日期之间的天数差
            LocalDate startdate = ieFinancManagements.getStartdate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate paydate = ieFinancManagementm.getPaydate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            long daysBetween = ChronoUnit.DAYS.between(startdate,paydate);
            String remark = "本加息"+ ieFinancManagementm.getPayamount().setScale(2, BigDecimal.ROUND_HALF_UP)+"*"+ieFinancManagements.getFinamonrate()+"/30"+"*"+daysBetween+"+"+ieFinancManagementm.getPayamount().setScale(2, BigDecimal.ROUND_HALF_UP);
            iePayments.setRemark(remark);
            iePayments.setPersonId(ieFinancManagements.getEmpid());
            iePayments.setEmployeeId(ieFinancManagements.getEmployeeid());
            iePayments.setEmployeeNo(ieFinancManagements.getEmployeeno());

            //单证员id
            HrEmployeex hrEmployeex = hrEmployeexServiceImpl.getById(ieFinancManagements.getEmployeeid());
            if(hrEmployeex != null && hrEmployeex.getStrength() != null) {
                iePayments.setEmpid1(Long.valueOf(hrEmployeex.getStrength()));
            }
            //合作方级别
            if(hrEmployeex != null && hrEmployeex.getFirstname() != null) {
                iePayments.setBankListNo(hrEmployeex.getFirstname());
            }

            iePayments.setEmpid1(ieFinancManagements.getEmployeeid());
            iePayments.setDeptId(ieFinancManagements.getDeptid());
            iePayments.setCoNameJc("HYIE");
            iePayments.setDocId(ieFinancManagements.getPkid());
            iePayments.setDocNo(ieFinancManagementm.getDocno());
            iePayments.setTeamId(ieFinancManagements.getTeamid());
            iePayments.setPayStatus("0A");
            iePayments.setCoType("O");
            iePayments.setAuditStatus("D");
            iePayments.setPayFrom("SU03");
            iePayments.setDocmid(ieFinancManagementm.getPkid());
           // iePayments.setDocNo(ieFinancManagementm.getDocno());
            iePaymentsMapper.insert(iePayments);
            // 付款单子表插入数据
            IePaymentm iePaymentm = new IePaymentm();
            iePaymentm.setPayNo(iePayments.getPayNo());
            iePaymentm.setAcctCode("0");
            iePaymentm.setPayItem("利息");
            iePaymentm.setPayType("1");
            iePaymentm.setDeptId(ieFinancManagements.getDeptid());
            iePaymentm.setDueSum(ieFinancManagementm.getPayamtrest());
            iePaymentm.setEmployeeId(ieFinancManagements.getEmployeeid());
            iePaymentm.setModDate(iePayments.getBillDate());
            LoginUser loginUser = LoginHelper.getLoginUser();
            if (LoginHelper.isSuperAdmin()) {

                loginUser.setEmployeeid(1988L);
            }
            iePaymentm.setEmpId(loginUser.getEmployeeid());
            //变更paymentsid值和付款单号payNo
            ieFinancManagementm.setPayno(iePayments.getPayNo());
            ieFinancManagementm.setPaysid( iePaymentsMapper.selectById(iePayments.getPayNo()).getPaymentsid());
            baseMapper.updateById(ieFinancManagementm);
            iePaymentmMapper.insert(iePaymentm);

            //更新
            return iePayments.getPayNo();

        }else {
            IeFinancManagements ieFinancManagements = ieFinancManagementsMapper.selectById(pkid);

        }
        return null;
    }
}
