package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IePaymentm;
import org.dromara.system.domain.proc.OrderNoStatusVo;
import org.dromara.system.domain.vo.IePaymentmVo;


import java.util.List;
import java.util.Map;

/**
 * 付款单子表Mapper接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Mapper
public interface IePaymentmMapper extends BaseMapperPlus<IePaymentm, IePaymentmVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param IePaymentms
     * @return
     */
    boolean saveBatchCom(List<IePaymentm> IePaymentms);

    List<OrderNoStatusVo> selectItemJieSuanInvoice(@Param("payNo") String payNo);

    List<IePaymentm> selectByPayNo(String payNo);

    Map<String, Object> selectEmpInfoByEmployeeId(@Param("employeeId") Long employeeId);

}
