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
 * 审批组对象 IE_AuditGroup
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_AuditGroup")
public class IeAuditgroup extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "AuditGroupID", type = IdType.AUTO)
    private Long AuditGroupID;

    /**
     * 审批组编号
     */
    @TableField("AuditGroupNo")
    private String AuditGroupNo;

    /**
     * 部门id
     */
    @TableField("DeptID")
    private Long DeptID;

    /**
     * 单据编号
     */
    @TableField("ObjectNo")
    private String ObjectNo;

    /**
     * AuditClass
     */
    @TableField("AuditClass")
    private Long AuditClass;

    /**
     * Contral
     */
    @TableField("Contral")
    private String Contral;

    /**
     * 审批类型
     */
    @TableField("audittype")
    private Long audittype;

    /**
     * ConditionFlag
     */
    @TableField("ConditionFlag")
    private Long ConditionFlag;

    private String auditdesc;


}
