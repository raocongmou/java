package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeJesuanPay;
import org.dromara.system.domain.vo.IeJesuanPayVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.HashMap;
import java.util.List;

/**
 * 出口结算单付款信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Mapper
public interface IeJesuanPayMapper extends BaseMapperPlus<IeJesuanPay, IeJesuanPayVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeJesuanPays
     * @return
    */
    boolean saveBatchCom(List<IeJesuanPay> IeJesuanPays);

    Page<IeJesuanPayVo> selectVoPageWithCompanyno(@Param("page") Page<IeJesuanPay> page,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeJesuanPay> wrapper);

    Double getYjs(@Param("paymentMID") Long paymentMID);

    HashMap<String, Object> getPay(@Param("paymentMID") Long paymentMID);

    Double getYjsForAudit(@Param("paymentMID") Long paymentMID);
}
