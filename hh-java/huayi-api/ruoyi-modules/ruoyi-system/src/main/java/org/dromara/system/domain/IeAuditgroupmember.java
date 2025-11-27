package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 审批组详情对象 ie_auditgroupmember
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_auditgroupmember")
public class IeAuditgroupmember extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 审批组编号
     */
    @TableField("auditgroupno")
    private String auditgroupno;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 单据编号
     */
    @TableField("objectno")
    private String objectno;

    /**
     * auditclass
     */
    @TableField("auditclass")
    private Long auditclass;

    /**
     * audittype
     */
    @TableField("audittype")
    private Long audittype;

    /**
     * 用户id
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * auditcomm
     */
    @TableField("auditcomm")
    private String auditcomm;

    /**
     * deptid1
     */
    @TableField("deptid1")
    private Long deptid1;

    /**
     * contral
     */
    @TableField("contral")
    private String contral;




}
