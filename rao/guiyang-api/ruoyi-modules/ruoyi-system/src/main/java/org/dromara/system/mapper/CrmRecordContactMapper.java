package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.CrmRecordContact;
import org.dromara.system.domain.vo.CrmRecordContactVo;

/**
 * 跟进记录Mapper接口
 *
 * @author LionLi
 * @date 2025-08-04
 */
@Mapper
public interface CrmRecordContactMapper extends BaseMapperPlus<CrmRecordContact, CrmRecordContactVo> {

}
