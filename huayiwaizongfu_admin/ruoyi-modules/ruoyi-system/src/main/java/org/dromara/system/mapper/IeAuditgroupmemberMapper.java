package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeAuditgroupmember;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 审批组详情Mapper接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Mapper
public interface IeAuditgroupmemberMapper extends BaseMapperPlus<IeAuditgroupmember, IeAuditgroupmemberVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     * @param IeAuditgroupmembers
     * @return
     */
    boolean saveBatchCom(List<IeAuditgroupmember> IeAuditgroupmembers);

    Page<IeAuditgroupmemberVo> selectVoPagep(@Param("page") Page<IeAuditgroupmember> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeAuditgroupmember> lqw);

    IeAuditgroupmemberVo selectVById(@Param("pkid") Long pkid);
}
