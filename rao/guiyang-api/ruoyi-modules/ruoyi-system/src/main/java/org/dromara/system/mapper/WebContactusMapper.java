package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.WebContactus;
import org.dromara.system.domain.vo.WebContactusVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 官网联系我们的提交单Mapper接口
 *
 * @author Xsx
 * @date 2025-10-23
 */
@Mapper
public interface WebContactusMapper extends BaseMapperPlus<WebContactus, WebContactusVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param WebContactuss
     * @return
    */
    boolean saveBatchCom(List<WebContactus> WebContactuss);
}
