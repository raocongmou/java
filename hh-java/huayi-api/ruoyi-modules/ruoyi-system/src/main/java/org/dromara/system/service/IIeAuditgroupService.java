package org.dromara.system.service;

import org.dromara.system.domain.IeAuditgroup;
import org.dromara.system.domain.vo.IeAuditgroupVo;
import org.dromara.system.domain.bo.IeAuditgroupBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 审批组Service接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
public interface IIeAuditgroupService {

    /**
     * 查询审批组
     *
     * @param AuditGroupID 主键
     * @return 审批组
     */
    IeAuditgroupVo queryById(Long AuditGroupID);

    /**
     * 分页查询审批组列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批组分页列表
     */
    TableDataInfo<IeAuditgroupVo> queryPageList(IeAuditgroupBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的审批组列表
     *
     * @param bo 查询条件
     * @return 审批组列表
     */
    List<IeAuditgroupVo> queryList(IeAuditgroupBo bo);

    /**
     * 新增审批组
     *
     * @param bo 审批组
     * @return 是否新增成功
     */
    Boolean insertByBo(IeAuditgroupBo bo);

    /**
     * 修改审批组
     *
     * @param bo 审批组
     * @return 是否修改成功
     */
    Boolean updateByBo(IeAuditgroupBo bo);

    /**
     * 校验并批量删除审批组信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeAuditgroupBo> IeAuditgroupBos);


    IeAuditgroupVo getAuditGroupOne(IeAuditgroupBo law);
}
