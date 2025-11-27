package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInvcontactinfo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 单证联系信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-07
 */
@Mapper
public interface IeInvcontactinfoMapper extends BaseMapperPlus<IeInvcontactinfo, IeInvcontactinfoVo> {


    boolean saveBatchCom(List<IeInvcontactinfo> ieInvcontactinfos);
}
