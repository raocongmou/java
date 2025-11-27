package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpinvSettles;
import org.dromara.system.domain.HhywIsinvoices;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.system.domain.bo.HhywIsinvoicesBo;
import org.dromara.system.domain.vo.HhywIsinvoicesVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内销售开票商品表Mapper接口
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Mapper

public interface HhywIsinvoicesMapper extends BaseMapperPlus<HhywIsinvoices, HhywIsinvoicesVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywIsinvoicess
     * @return
    */
    boolean saveBatchCom(List<HhywIsinvoices> HhywIsinvoicess);

    Page<HhywIsinvoicesVo> selectVoPageEx( @Param("fields") String fields,
                                           @Param("whereOr") String whereOr,
                                           @Param("page") Page<HhywIsinvoices> page,
                                           @Param("bo") HhywIsinvoicesBo bo,
                                           @Param(Constants.WRAPPER) Wrapper<HhywIsinvoices> queryWrapper);
}
