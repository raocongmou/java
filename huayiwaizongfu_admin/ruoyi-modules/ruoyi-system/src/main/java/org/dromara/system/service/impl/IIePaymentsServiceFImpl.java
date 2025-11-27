package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IePayments;
import org.dromara.system.domain.bo.IePaymentsBo;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.mapper.IePaymentsMapper;
import org.dromara.system.service.IIePaymentsService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * <b>付款单，用于远期结汇</b>
 * <pre>
 * 描述<br/>
 * 作用：；<br/>
 * 限制：；<br/>
 * </pre>
 *
 * @author 陈洋（1275）
 * @date 2025/2/26 11:27
 */
@RequiredArgsConstructor
@Service
@DS("sqlserverdb")
public class IIePaymentsServiceFImpl extends ServiceImpl<IePaymentsMapper, IePayments> implements IIePaymentsService {


    private final  IePaymentsMapper baseMapper;


    /**
     * 分页查询付款单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单分页列表
     */
    @Override
    public TableDataInfo<IePaymentsVo> queryPageList(IePaymentsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePayments> lqw = buildQueryWrapper(bo);
        Page<IePaymentsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IePaymentsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    @Override
    public List<IePaymentsVo> queryList(IePaymentsBo bo) {
        LambdaQueryWrapper<IePayments> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }


    private LambdaQueryWrapper<IePayments> buildQueryWrapper(IePaymentsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePayments> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPayNo()), IePayments::getPayNo, bo.getPayNo());
        lqw.eq(bo.getBillDate() != null, IePayments::getBillDate, bo.getBillDate());
        lqw.eq(bo.getDuePayDate() != null, IePayments::getDuePayDate, bo.getDuePayDate());
        lqw.eq(StringUtils.isNotBlank(bo.getPayType()), IePayments::getPayType, bo.getPayType());
        lqw.eq(StringUtils.isNotBlank(bo.getPayMode()), IePayments::getPayMode, bo.getPayMode());
        lqw.like(StringUtils.isNotBlank(bo.getBankName()), IePayments::getBankName, bo.getBankName());
        lqw.eq(StringUtils.isNotBlank(bo.getAccountNo()), IePayments::getAccountNo, bo.getAccountNo());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxNo()), IePayments::getTaxNo, bo.getTaxNo());
        lqw.like(StringUtils.isNotBlank(bo.getRcvCoName()), IePayments::getRcvCoName, bo.getRcvCoName());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), IePayments::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(bo.getExchRate() != null, IePayments::getExchRate, bo.getExchRate());
        lqw.eq(bo.getDueAmount() != null, IePayments::getDueAmount, bo.getDueAmount());
        lqw.eq(bo.getDueAmountS() != null, IePayments::getDueAmountS, bo.getDueAmountS());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IePayments::getRemark, bo.getRemark());
        lqw.eq(bo.getPersonID() != null, IePayments::getPersonId, bo.getPersonID());
        lqw.eq(bo.getEmployeeID() != null, IePayments::getEmployeeId, bo.getEmployeeID());
        lqw.eq(bo.getDeptID() != null, IePayments::getDeptId, bo.getDeptID());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyNo()), IePayments::getCompanyNo, bo.getCompanyNo());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), IePayments::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IePayments::getCoNameJc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getBanknum()), IePayments::getBankName, bo.getBanknum());
        lqw.eq(bo.getDocid() != null, IePayments::getDocId, bo.getDocid());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), IePayments::getDocNo, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getCotype()), IePayments::getCoType, bo.getCotype());
        return lqw;
    }

}
