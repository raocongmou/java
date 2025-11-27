package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpnoticm;
import org.dromara.system.domain.vo.HhywImpnoticmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品明细表Mapper接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Mapper
public interface HhywImpnoticmMapper extends BaseMapperPlus<HhywImpnoticm, HhywImpnoticmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpnoticms
     * @return
    */
    boolean saveBatchCom(List<HhywImpnoticm> HhywImpnoticms);

    BigDecimal sumArrivedQty(@Param("ordermid") Long ordermid,  @Param("impnoticsid") Long impnoticsid);

    BigDecimal sumInQuantityByStatus(@Param("impordersid") Long impordersid,
                                     @Param("pdtid") String pdtid,
                                     @Param("auditStatus") String auditStatus);


}
