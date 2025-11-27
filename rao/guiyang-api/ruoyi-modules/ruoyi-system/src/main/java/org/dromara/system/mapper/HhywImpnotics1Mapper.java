package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywImpnotics1;
import org.dromara.system.domain.vo.HhywImpnotics1Vo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 进口到单辅助Mapper接口
 *
 * @author Xsx
 * @date 2025-09-01
 */
@Mapper

public interface HhywImpnotics1Mapper extends BaseMapperPlus<HhywImpnotics1, HhywImpnotics1Vo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpnotics1s
     * @return
    */
    boolean saveBatchCom(List<HhywImpnotics1> HhywImpnotics1s);
}
