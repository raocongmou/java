package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywCheckinStock;
import org.dromara.system.domain.vo.HhywCheckinStockVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 入库单辅助Mapper接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Mapper

public interface HhywCheckinStockMapper extends BaseMapperPlus<HhywCheckinStock, HhywCheckinStockVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywCheckinStocks
     * @return
    */
    boolean saveBatchCom(List<HhywCheckinStock> HhywCheckinStocks);
}
