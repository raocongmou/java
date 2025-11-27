package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 非实时结汇客户对象 ie_contact_blacklist
 *
 * @author Xsx
 * @date 2025-02-05
 */
@Data
@DS("sqlserverdb")
@TableName("ie_contact_blacklist")
public class IeContactBlacklist {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "docid", type = IdType.AUTO)
    private Long docid;

    /**
     * 类型
     */
    @TableField("doctype")
    private String doctype;

    /**
     * 客户名称
     */
    @TableField("coname")
    private String coname;

    /**
     * 业务员部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 录入人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 录入日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 黑名单
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 业务员
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 所属团队
     */
    @TableField("teamid")
    private Long teamid;

    @TableField("validdate")
    private Date validdate;

    @TableField("hscode")
    private String hscode;

    @TableField("countrynamee")
    private String countrynamee;




}
