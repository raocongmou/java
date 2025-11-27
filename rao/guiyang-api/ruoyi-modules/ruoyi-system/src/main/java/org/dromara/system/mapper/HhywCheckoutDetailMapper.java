package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywCheckoutDetail;
import org.dromara.system.domain.bo.HhywCheckoutDetailBo;
import org.dromara.system.domain.vo.HhywCheckoutDetailVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 出库单辅助Mapper接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Mapper

public interface HhywCheckoutDetailMapper extends BaseMapperPlus<HhywCheckoutDetail, HhywCheckoutDetailVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywCheckoutDetails
     * @return
    */
    boolean saveBatchCom(List<HhywCheckoutDetail> HhywCheckoutDetails);

    int updateByPkid(@Param("bo") HhywCheckoutDetailBo bo);
}
