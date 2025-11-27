package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.DecMatchM;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.vo.DecMatchMVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;

/**
 * 匹配分析商品表Mapper接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Mapper
public interface DecMatchMMapper extends BaseMapperPlus<DecMatchM, DecMatchMVo> {
    Page<VIeInvoicesVo> getInvoList(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoices> lqw, @Param("page") Page<VIeInvoicesVo> build, Long userId);
}
