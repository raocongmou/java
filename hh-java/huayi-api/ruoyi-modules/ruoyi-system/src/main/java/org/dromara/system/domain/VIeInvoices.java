package org.dromara.system.domain;

import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @TableName v_ie_invoices
 */
@TableName(value ="v_ie_invoices")
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
public class VIeInvoices extends IeInvoices implements Serializable {

    /**
     *
     */
    private String statustitle;

    /**
     *
     */
    private String invoicetypename;

    /**
     *
     */
    private String auditstatustitle;

    /**
     *
     */
    private String deptname;

    /**
     *
     */
    @TableField("EmployeeName")
    private String EmployeeName;

    /**
     *
     */
    private String employeeno;


    /**
     *
     */
    @TableField("EMPName")
    private String EMPName;

    /**
     *
     */
    private String convertInvoicedate;

    /**
     *
     */
    private String convertJhdate1;

    /**
     *
     */
    private String convertLatshipdate;

    /**
     *
     */
    private String convertExpdate;

    /**
     *
     */
    private String convertIssuedate;


    private String personid;
    private String teamtitle;




    @TableField(exist = false)
    private static final long serialVersionUID = 1L;


    @JsonProperty("finTakeOverManName")
    @TableField("finTakeOverManName")
    private String finTakeOverManName;
    @JsonProperty("invTakeOverManName")
    @TableField("invTakeOverManName")
    private String invTakeOverManName;


}
