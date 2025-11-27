package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.FileauditQueryVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.vo.IeFileprocessVo;
import org.dromara.system.domain.bo.IeFileprocessBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.*;

/**
 * 审批流程Service接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
public interface IIeFileprocessService {

    /**
     * 查询审批流程
     *
     * @param processid 主键
     * @return 审批流程
     */
    IeFileprocessVo queryById(Long processid);

    /**
     * 分页查询审批流程列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 审批流程分页列表
     */
    TableDataInfo<IeFileprocessVo> queryPageList(IeFileprocessBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的审批流程列表
     *
     * @param bo 查询条件
     * @return 审批流程列表
     */
    List<IeFileprocessVo> queryList(IeFileprocessBo bo);

    /**
     * 新增审批流程
     *
     * @param bo 审批流程
     * @return 是否新增成功
     */
    Boolean insertByBo(IeFileprocessBo bo);

    /**
     * 修改审批流程
     *
     * @param bo 审批流程
     * @return 是否修改成功
     */
    Boolean updateByBo(IeFileprocessBo bo);

    /**
     * 校验并批量删除审批流程信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeFileprocessBo> IeFileprocessBos);

    List<IeAuditgroupmemberVo> getNextAudit(Map<String, Object> map);

    List<HashMap<String, Object>> getAuditprocess(Map<String, Object> map);


    boolean auditcancel(spFileaudit spf, Long userId);

    boolean afterAuditcancel(spFileaudit spf, Long userId, String auditstatus);

    int auditcancel(spFileaudit spf);

    List<HashMap<String, Object>> spGetAuditgroup(Map<String, Object> mp);

    void audit(spFileaudit spf, Long empid);

    List<HashMap<String, Object>> spGetAuditgroup(spFileaudit spf);

    Integer apply(spFileaudit spf, Long empid);

    void undo(spFileaudit spf, Long empid);

    ArrayList<HashMap<String, Object>> getAuditTrace(Map<String, Object> mp);

    List<FileauditQueryVo> auditlist(Map<String, Object> mp);

    JSONObject checkbtn(JSONObject param);

    boolean auditapply(spFileaudit spf, Long employeeid);
}
