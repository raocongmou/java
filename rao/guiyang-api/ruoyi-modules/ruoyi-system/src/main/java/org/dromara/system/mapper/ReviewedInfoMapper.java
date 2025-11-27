package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.ReviewedInfo;
import org.dromara.system.domain.vo.ReviewedInfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 用户待审批记录Mapper接口
 *
 * @author Xsx
 * @date 2025-07-15
 */
@Mapper
public interface ReviewedInfoMapper extends BaseMapperPlus<ReviewedInfo, ReviewedInfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param ReviewedInfos
     * @return
    */
    boolean saveBatchCom(List<ReviewedInfo> ReviewedInfos);
}
