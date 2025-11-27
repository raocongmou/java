package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeInvoicempending;
import org.dromara.system.domain.vo.IeInvoicempendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 单证受理商品Mapper接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Mapper
public interface IeInvoicempendingMapper extends BaseMapperPlus<IeInvoicempending, IeInvoicempendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInvoicempendings
     * @return
    */
    boolean saveBatchCom(List<IeInvoicempending> IeInvoicempendings);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<IeInvoicempendingVo> selectVoPageV(@Param("page") Page<Object> build, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoicempending> lqw);
}
