package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.Handiao;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.vo.HandiaoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.List;

/**
 * 函调及代理证管理Mapper接口
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Mapper
public interface HandiaoMapper extends BaseMapperPlus<Handiao, HandiaoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param Handiaos
     * @return
    */
    boolean saveBatchCom(List<Handiao> Handiaos);

    Page<HandiaoVo> selectVoPageEx(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<Handiao> lqw);

    Page<VIeInvoicesVo> getInvoList(@Param(Constants.WRAPPER) Wrapper<IeInvoices> lqw, @Param("page") Page<IeInvoices> page);
}
