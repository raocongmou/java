package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IePocontactinfo;
import org.dromara.system.domain.vo.IePocontactinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内采购合同-联系信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Mapper
public interface IePocontactinfoMapper extends BaseMapperPlus<IePocontactinfo, IePocontactinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePocontactinfos
     * @return
    */
    boolean saveBatchCom(List<IePocontactinfo> IePocontactinfos);
}
