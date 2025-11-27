package org.dromara.system.service;

import org.dromara.system.domain.IeAuditgroupmember;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.bo.IeAuditgroupmemberBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 审批组详情Service接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
public interface IIeAuditgroupmemberService {

    /**
     * 查询审批组详情
     *
     * @param pkid 主键
     * @return 审批组详情
     */
    IeAuditgroupmemberVo queryById(Long pkid);

    /**
     * 分页查询审批组详情列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批组详情分页列表
     */
    TableDataInfo<IeAuditgroupmemberVo> queryPageList(IeAuditgroupmemberBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的审批组详情列表
     *
     * @param bo 查询条件
     * @return 审批组详情列表
     */
    List<IeAuditgroupmemberVo> queryList(IeAuditgroupmemberBo bo);

    /**
     * 新增审批组详情
     *
     * @param bo 审批组详情
     * @return 是否新增成功
     */
    Boolean insertByBo(IeAuditgroupmemberBo bo);

    /**
     * 修改审批组详情
     *
     * @param bo 审批组详情
     * @return 是否修改成功
     */
    Boolean updateByBo(IeAuditgroupmemberBo bo);

    /**
     * 校验并批量删除审批组详情信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeAuditgroupmemberBo> IeAuditgroupmemberBos);

    IeAuditgroupmemberVo queryVById(Long pkid);
}
