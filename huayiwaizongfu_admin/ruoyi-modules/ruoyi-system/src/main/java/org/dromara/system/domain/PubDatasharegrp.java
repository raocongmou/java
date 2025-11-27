package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 共享组对象 pub_datasharegrp
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("pub_datasharegrp")
public class PubDatasharegrp extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 共享组主键
     */
    @TableId(value = "sharegrpid", type = IdType.AUTO)
    private Long sharegrpid;

    /**
     * 共享组名称
     */
    @TableField("sharegrpname")
    private String sharegrpname;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 控制符
     */
    @TableField("control")
    private String control;

    /**
     * 部门标识
     */
    @TableField("deptflag")
    private String deptflag;

    /**
     * 部门id
     */
    @TableField("deptid")
    private Long deptid;




}
