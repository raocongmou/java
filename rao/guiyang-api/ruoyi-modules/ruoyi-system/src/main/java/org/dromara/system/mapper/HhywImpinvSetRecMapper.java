package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywImpinvSetRec;
import org.dromara.system.domain.vo.HhywImpinvSetRecVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 结算单收款信息Mapper接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Mapper

public interface HhywImpinvSetRecMapper extends BaseMapperPlus<HhywImpinvSetRec, HhywImpinvSetRecVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpinvSetRecs
     * @return
    */
    boolean saveBatchCom(List<HhywImpinvSetRec> HhywImpinvSetRecs);
}
