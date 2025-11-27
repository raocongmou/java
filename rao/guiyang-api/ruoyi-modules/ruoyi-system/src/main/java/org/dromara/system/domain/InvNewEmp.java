package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 新增客户对象 Inv_new_emp
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("Inv_new_emp")
public class InvNewEmp extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;
    private String sbdate;


    private String conamejc;


    private String deptname;
    private String employeeno;
    private String employeename;
    private String empname;

    @TableField("employeename_js")
    private String employeename_js;




}
