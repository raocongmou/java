package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.ReviewedUserinfo;
import org.dromara.system.domain.vo.ReviewedUserinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 首页注册的待审核用户信息Mapper接口
 *
 * @author Xsx
 * @date 2025-07-14
 */
@Mapper
public interface ReviewedUserinfoMapper extends BaseMapperPlus<ReviewedUserinfo, ReviewedUserinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param ReviewedUserinfos
     * @return
    */
    boolean saveBatchCom(List<ReviewedUserinfo> ReviewedUserinfos);
}
