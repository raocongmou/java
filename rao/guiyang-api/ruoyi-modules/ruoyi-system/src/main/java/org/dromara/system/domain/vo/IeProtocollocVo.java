package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeProtocolloc;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


/**
 * 出口协议视图对象 IE_protocolLoc
 *
 * @author renke
 * @date 2025-01-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeProtocolloc.class)
public class IeProtocollocVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("protocolID")
    private Long protocolID;

    /**
     * 录入时间
     */
    @JsonProperty("Inputdate")
    private Date Inputdate;

    /**
     * 协议号
     */
    @ExcelProperty(value = "协议号")
    @JsonProperty("protocolNo")
    private String protocolNo;

    /**
     * 业务员
     */
    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     * 录入者
     */
    @JsonProperty("EmpID")
    private Long EmpID;

    /**
     * 录入者姓名
     */
    @ExcelProperty(value = "录入者")
    @JsonProperty("EmpName")
    private String EmpName;

    /**
     * 业务员姓名
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("EmployeeName")
    private String EmployeeName;

    /**
     * 协议主要内容
     */
    @ExcelProperty(value = "协议主要内容")
    @JsonProperty("ProtocolText")
    private String ProtocolText;

    /**
     * 相关单据号
     */
    @ExcelProperty(value = "相关单据号")
    @JsonProperty("RefNo")
    private String RefNo;

    /**
     * 结算方式
     */
    @ExcelProperty(value = "结算方式")
    @JsonProperty("jstype")
    private String jstype;

    /**
     * 手续费率
     */
    @ExcelProperty(value = "手续费率")
    @JsonProperty("sxfrate")
    private BigDecimal sxfrate;

    /**
     * 期初余额
     */
    @ExcelProperty(value = "期初余额")
    @JsonProperty("yeamount")
    private BigDecimal yeamount;

    /**
     * 委托开始日期
     */
    @ExcelProperty(value = "委托开始日期")
    @JsonProperty("begindate")
    private Date begindate;

    /**
     * 委托结束日期
     */
    @ExcelProperty(value = "委托结束日期")
    @JsonProperty("enddate")
    private Date enddate;

    /**
     * 公司抬头简称
     */
    @ExcelProperty(value = "公司抬头简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 基准汇率
     */
    @ExcelProperty(value = "基准汇率")
    @JsonProperty("jzrate")
    private BigDecimal jzrate;

    /**
     * 最低服务费
     */
    @ExcelProperty(value = "最低服务费")
    @JsonProperty("minagentfee")
    private BigDecimal minagentfee;

    /**
     * 佣金率
     */
    @ExcelProperty(value = "佣金率")
    @JsonProperty("commrate")
    private BigDecimal commrate;

    /**
     * 实收费率
     */
    @ExcelProperty(value = "实收费率")
    @JsonProperty("feerate")
    private BigDecimal feerate;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeNo")
    private String employeeNo;

    /**
     * 部门名称
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("DeptName")
    private String DeptName;

    @ExcelProperty(value = "单证员")
    private String docName;

    @ExcelProperty(value = "结算员")
    private String payName;

    private List<IeProtocolrateVo> ieProtocolrateVoList;
}
