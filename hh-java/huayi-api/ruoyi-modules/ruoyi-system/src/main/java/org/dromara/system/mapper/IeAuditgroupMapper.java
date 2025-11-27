package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeAuditgroup;
import org.dromara.system.domain.vo.IeAuditgroupVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.HashMap;
import java.util.List;

/**
 * 审批组Mapper接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Mapper
public interface IeAuditgroupMapper extends BaseMapperPlus<IeAuditgroup, IeAuditgroupVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     * @param IeAuditgroups
     * @return
     */
    boolean saveBatchCom(List<IeAuditgroup> IeAuditgroups);

    HashMap<String,Object> pgetauditgroupno();
}
