package org.dromara.workflow.dubbo;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.workflow.api.domain.RemoteAdPaymentsService;
import org.dromara.workflow.domain.AdPayments;
import org.dromara.workflow.domain.bo.AdPaymentsBo;
import org.dromara.workflow.domain.vo.AdPaymentsVo;
import org.dromara.workflow.mapper.AdPaymentsMapper;
import org.dromara.workflow.service.impl.AdPaymentsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * RPC给AdPayments远程调用的
 */
@Service
@DubboService
@RequiredArgsConstructor
public class RemoteAdPaymentsServiceImpl implements RemoteAdPaymentsService {


    private final AdPaymentsServiceImpl adPaymentsService;

    /**
     * 查询付款单流程审批
     *
     * @param id 主键
     * @return 付款单流程审批
     */
    @Override
    public HashMap<String, Object> queryById(Long id){
        AdPaymentsVo adPaymentsVo = adPaymentsService.queryById(id);
        return (HashMap<String, Object>) BeanUtil.beanToMap(adPaymentsVo);
    }
    @Autowired
    private final AdPaymentsMapper baseMapper;

    @Override
    public HashMap<String, Object> queryByDocentry(Long docentry){
        LambdaQueryWrapper<AdPayments> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(AdPayments::getDocentry, docentry);
        AdPayments adPayments = baseMapper.selectOne(lambdaQueryWrapper);
        return (HashMap<String, Object>) BeanUtil.beanToMap(adPayments);
    }


    /**
     * 新增付款单流程审批
     *
     * @param bo 付款单流程审批
     * @return 是否新增成功
     */
    @Override
    public HashMap<String, Object> insertByBo(HashMap<String, Object> bo) {
        AdPaymentsBo bean = BeanUtil.toBean(bo, AdPaymentsBo.class);
        AdPaymentsVo adPaymentsVo = adPaymentsService.insertByBo(bean);
        return (HashMap<String, Object>) BeanUtil.beanToMap(adPaymentsVo);
    }



}
