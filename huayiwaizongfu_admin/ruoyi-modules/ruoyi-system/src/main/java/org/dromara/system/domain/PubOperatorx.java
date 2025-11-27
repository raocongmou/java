package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 账号登录信息对象 Pub_OperatorX
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("Pub_OperatorX")
public class PubOperatorx extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("OperatorID")
    private Long OperatorID;

    /**
     * 登录名
     */
    @TableField("LogName")
    private String LogName;

    /**
     * 用户名
     */
    @TableField("OperatorNo")
    private String OperatorNo;

    /**
     * 关联用户id
     */
    @TableField("EmployeeID")
    private Long EmployeeID;

    /**
     * 备注
     */
    @TableField("Description")
    private String Description;

    /**
     * 密码
     */
    @TableField("PassWord")
    private String PassWord;

    /**
     * 昵称
     */
    @TableField("UserName")
    private String UserName;




}
