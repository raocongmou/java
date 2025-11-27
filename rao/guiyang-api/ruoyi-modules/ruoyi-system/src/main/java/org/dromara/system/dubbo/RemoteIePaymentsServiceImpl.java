//package org.dromara.system.dubbo;
//
//import cn.hutool.core.bean.BeanUtil;
//import lombok.RequiredArgsConstructor;
//import org.apache.dubbo.config.annotation.DubboService;
//import org.dromara.system.api.RemoteIePaymentsService;
//import org.dromara.system.domain.bo.IePaymentsBo;
//import org.dromara.system.service.IIePaymentsService;
//
//import java.util.Map;
//
//@DubboService
//@RequiredArgsConstructor
//public class RemoteIePaymentsServiceImpl implements RemoteIePaymentsService {
//
//    private final IIePaymentsService iePaymentsService;
//
//    @Override
//    public Boolean updateByBo(Map<String, Object> requestbo){
//        IePaymentsBo bo = BeanUtil.toBean(requestbo, IePaymentsBo.class);
//        return iePaymentsService.updateByBo(bo);
//    }
//}
