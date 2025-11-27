package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeInvoicem;
import org.dromara.system.domain.vo.IeInvoicemVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.HashMap;

/**
 * 出口单证商品明细Mapper接口
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Mapper
public interface IeInvoicemMapper extends BaseMapperPlus<IeInvoicem, IeInvoicemVo> {
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<HashMap<String,Object>> selectVoPageV(@Param("page") Page<Object> build, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoicem> lqw);
}
