package org.dromara.system.domain;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

@TableName(value ="ie_v_PurchaseOrderS")
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
public class IeVPurchaseOrderS  extends IePurchaseorders {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 业务员
     */
    @TableField(value = "EmployeeName")
    private String EmployeeName;

    /**
     * 部门名字
     */
    @TableField(value = "deptname")
    private String deptname;
    /**
     * 录入人
     */
    @TableField(value = "empname")
    private String empname;

    @TableField(value = "employeeno")
    private String employeeno;


}
