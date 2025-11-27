package org.dromara.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;

@Data
public class DecHeadPageVo extends DecHeadVo {

    private Long pkid;

    /**
     * 匹配
     */
    private Long matchflag;
    /**
     * 出口发票号
     */
    private String invoiceno;

    /**
     * 业务员
     */
    private Long employeeid;

    /**
     * 业务员
     */
    private String employeeName;

    /**
     * 部门
     */
    private Long deptid;
    /**
     * 部门
     */
    private String deptName;

    /**
     * 单证员
     */
    private Long empid;
    /**
     * 单证员
     */
    private String empName;

    /**
     * 确认
     */
    private Long confirm;

    /**
     * 确认人
     */
    private Long confirmid;

    /**
     * 确认人
     */
    private String confirmName;

    /**
     * 确认日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date confirmdate;
    /**
     * 状态
     */
    private String docstatus;
    /**
     * 状态
     */
    private String docstatusName;

    /**
     * 预录入单单证已交接
     */
    private String isInvTakeOver;

    /**
     * 预录入单日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date InvTakeOverDate;
    /**
     * 公司简称
     */
    private String conamejc;
    /**
     * 监管方式
     */
    private String tradeModeName;
    /**
     * 出口口岸
     */
    @JsonProperty("iEPortName")
    private String iEPortName;
    /**
     * 运抵国
     */
    private String tradeCountryName;
    /**
     * 指运港
     */
    private String distinatePortName;

    /**
     * 公司简称
     */
    private String tradeShortName;
}
