package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywImpinvSetPayfee;
import org.dromara.system.domain.vo.HhywImpinvSetPayfeeVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 结算单付款费用信息Mapper接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Mapper

public interface HhywImpinvSetPayfeeMapper extends BaseMapperPlus<HhywImpinvSetPayfee, HhywImpinvSetPayfeeVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpinvSetPayfees
     * @return
    */
    boolean saveBatchCom(List<HhywImpinvSetPayfee> HhywImpinvSetPayfees);
}
