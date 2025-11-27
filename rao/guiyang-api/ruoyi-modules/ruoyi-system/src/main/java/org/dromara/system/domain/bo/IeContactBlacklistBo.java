package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeContactBlacklist;

import java.io.Serial;
import java.util.Date;

/**
 * 非实时结汇客户业务对象 ie_contact_blacklist
 *
 * @author Xsx
 * @date 2025-02-05
 */
@Data
@AutoMapper(target = IeContactBlacklist.class, reverseConvertGenerate = false)
public class IeContactBlacklistBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long docid;

    /**
     * 类型
     */
    private String doctype;

    /**
     * 客户名称
     */
    @NotBlank(message = "客户名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String coname;

    /**
     * 业务员部门
     */
    @NotNull(message = "业务员部门不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long deptid;

    /**
     * 录入人
     */
    @NotNull(message = "录入人不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long empid;

    /**
     * 录入日期
     */
    @NotNull(message = "录入日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date docdate;

    /**
     * 审批状态
     */
    @NotBlank(message = "审批状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String auditstatus;

    /**
     * 黑名单
     */
    private Long flag1;

    /**
     * 备注
     */
    private String remark;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long employeeid;

    /**
     * 所属团队
     */
    @NotNull(message = "所属团队不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long teamid;


    /**
     * 所属团队名称
     */
    private String deptTeam;

    private String sd01;

    private String iniQuerySyntax1;

}
