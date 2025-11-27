package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpinvSetWare;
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
 * 结算单出入库信息视图对象 hhyw_impinv_set_ware
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpinvSetWare.class)
public class HhywImpinvSetWareVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 主表ID
     */
    @ExcelProperty(value = "主表ID")
    @JsonProperty("settleid")
    private Long settleid;

    /**
     * 主表结算单号
     */
    @ExcelProperty(value = "主表结算单号")
    @JsonProperty("settleno")
    private String settleno;

    /**
     * 出入库单字，入或者出
     */
    @ExcelProperty(value = "出入库单字，入或者出")
    @JsonProperty("warehsw")
    private String warehsw;

    /**
     * 出入库单号
     */
    @ExcelProperty(value = "出入库单号")
    @JsonProperty("warehsno")
    private Long warehsno;

    /**
     * 出库单主表ID
     */
    @ExcelProperty(value = "出库单主表ID")
    @JsonProperty("warehsid")
    private Long warehsid;

    /**
     *  出库单明细ID
     */
    @ExcelProperty(value = " 出库单明细ID")
    @JsonProperty("warehsmid")
    private Long warehsmid;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 原币金额
     */
    @ExcelProperty(value = "原币金额")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * CNY金额
     */
    @ExcelProperty(value = "CNY金额")
    @JsonProperty("amount2")
    private BigDecimal amount2;

    /**
     * 出入库日期
     */
    @ExcelProperty(value = "出入库日期")
    @JsonProperty("waredate")
    private Date waredate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 往来编码
     */
    @ExcelProperty(value = "往来编码")
    @JsonProperty("custno")
    private String custno;

    /**
     * 往来名称
     */
    @ExcelProperty(value = "往来名称")
    @JsonProperty("custname")
    private String custname;

    /**
     * 仓库编码
     */
    @ExcelProperty(value = "仓库编码")
    @JsonProperty("warelocno")
    private String warelocno;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    @JsonProperty("wareloc")
    private String wareloc;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("refno")
    private String refno;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag")
    private Long flag;

    /**
     * 系统时间
     */
    @ExcelProperty(value = "系统时间")
    @JsonProperty("sysdate")
    private Date sysdate;

    private BigDecimal srksl;

    /**
     * 出入库数量
     */
    private BigDecimal quantity;
}
