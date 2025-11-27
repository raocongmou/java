package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInvcontactinfopending;
import org.dromara.system.domain.vo.IeInvcontactinfopendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 单证受理联系信息Mapper接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Mapper
public interface IeInvcontactinfopendingMapper extends BaseMapperPlus<IeInvcontactinfopending, IeInvcontactinfopendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInvcontactinfopendings
     * @return
    */
    boolean saveBatchCom(List<IeInvcontactinfopending> IeInvcontactinfopendings);
}
