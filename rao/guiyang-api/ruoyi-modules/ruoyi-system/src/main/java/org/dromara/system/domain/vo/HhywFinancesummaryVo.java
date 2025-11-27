package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywFinancesummary;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 进口资金台账视图对象 hhyw_financesummary
 *
 * @author Xsx
 * @date 2025-11-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywFinancesummary.class)
public class HhywFinancesummaryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行号（非自增）
     */
 //   @ExcelProperty(value = "行号", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "非=自增")
    @JsonProperty("rowNumber")
    private Long rowNumber;

    /**
     * 日期
     */
    @ExcelProperty(value = "日期")
    @JsonProperty("recDate")
    private Date recDate;

    /**
     * 往来单位
     */
    @ExcelProperty(value = "往来单位")
    @JsonProperty("coName")
    private String coName;

    /**
     * 编码
     */
    @ExcelProperty(value = "编码")
    @JsonProperty("rano")
    private String rano;

    /**
     * 进口单据号
     */
    @ExcelProperty(value = "进口单据号")
    @JsonProperty("orderNo")
    private String orderNo;

    /**
     * 项目
     */
    @ExcelProperty(value = "项目")
    @JsonProperty("itemType")
    private String itemType;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencyCode")
    private String currencyCode;

    /**
     * 收入金额
     */
    @ExcelProperty(value = "收入金额")
    @JsonProperty("amntfeeSum")
    private BigDecimal amntfeeSum;

    /**
     * 收入汇率
     */
    @ExcelProperty(value = "收入汇率")
    @JsonProperty("slexchRate")
    private BigDecimal slexchRate;

    /**
     * 收入金额（RMB）
     */
    @ExcelProperty(value = "收入金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "R=MB")
    @JsonProperty("amntfeeaSum")
    private BigDecimal amntfeeaSum;

    /**
     * 支出金额
     */
    @ExcelProperty(value = "支出金额")
    @JsonProperty("dueAmount")
    private BigDecimal dueAmount;

    /**
     * 支出汇率
     */
    @ExcelProperty(value = "支出汇率")
    @JsonProperty("zcexchRate")
    private BigDecimal zcexchRate;

    /**
     * 支出金额（RMB）
     */
    @ExcelProperty(value = "支出金额", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "R=MB")
    @JsonProperty("dueAmountS")
    private BigDecimal dueAmountS;

    /**
     * 余额
     */
    @ExcelProperty(value = "余额")
    @JsonProperty("oveRage")
    private BigDecimal oveRage;

    /**
     * 总余额
     */
    @ExcelProperty(value = "总余额")
    @JsonProperty("totalBalance")
    private BigDecimal totalBalance;

    /**
     * 客户编码
     */
    @ExcelProperty(value = "客户编码")
    @JsonProperty("employeeId")
    private Long employeeId;

    /**
     * 系统时间（默认当前时间）
     */
    @ExcelProperty(value = "系统时间", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "默=认当前时间")
    @JsonProperty("sysDate")
    private Date sysDate;

    /**
     * 收支类型
     */
    @ExcelProperty(value = "收支类型")
    @JsonProperty("szType")
    private String szType;

    private String employeeNameDisplay;

    @JsonProperty("employeeName")
    @ExcelProperty(value = "合作方名称")
    private String employeeName;


    @ExcelProperty(value = "部门")
    private String  deptName;

    @ExcelProperty(value = "业务员")
    private String  saleperSonName;

    @ExcelProperty(value = "合作方编号")
    private String  employeeNo;
    /**
     * 冻结
     */
    @ExcelProperty(value = "冻结")
    private Long JGCityID;


    /**
     * 指定单证员
     */

    private String Strength;

    /**
     * 指定结算员
     */
    @ExcelProperty(value = "指定结算员")
    private Long JobDutyID;

    /**
     * 委托方级别
     */
    @ExcelProperty(value = "级别")
    private String FirstName;

    @ExcelProperty(value = "指定单证员")
    private String strengthName;

    @ExcelProperty(value = "指定结算员")
    private String jobDutyName;



}
