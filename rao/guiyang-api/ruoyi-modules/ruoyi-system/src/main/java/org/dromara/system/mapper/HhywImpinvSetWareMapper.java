package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywImpinvSetWare;
import org.dromara.system.domain.vo.HhywImpinvSetWareVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 结算单出入库信息Mapper接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Mapper

public interface HhywImpinvSetWareMapper extends BaseMapperPlus<HhywImpinvSetWare, HhywImpinvSetWareVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpinvSetWares
     * @return
    */
    boolean saveBatchCom(List<HhywImpinvSetWare> HhywImpinvSetWares);
}
