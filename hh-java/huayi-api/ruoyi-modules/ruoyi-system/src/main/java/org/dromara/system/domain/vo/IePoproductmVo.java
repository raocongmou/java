package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IePoproductm;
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
 * 国内采购合同-商品清单视图对象 IE_POProductM
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePoproductm.class)
public class IePoproductmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("POProductID")
    private Long POProductID;

    /**
     * 采购合同号
     */
    @ExcelProperty(value = "采购合同号")
    @JsonProperty("PONo")
    private String PONo;

    /**
     * 公司商品号
     */
    @ExcelProperty(value = "公司商品号")
    @JsonProperty("PdtNo1")
    private String PdtNo1;

    /**
     * 商品名称
     */
    @ExcelProperty(value = "商品名称")
    @JsonProperty("ProdName")
    private String ProdName;

    /**
     * 规格
     */
    @ExcelProperty(value = "规格")
    @JsonProperty("Specification")
    private String Specification;

    /**
     * 销售单位
     */
    @ExcelProperty(value = "销售单位")
    @JsonProperty("UOM")
    private String UOM;

    /**
     * 单价
     */
    @ExcelProperty(value = "单价")
    @JsonProperty("UnitSTDCost")
    private BigDecimal UnitSTDCost;

    /**
     * 换汇成本
     */
    @ExcelProperty(value = "换汇成本")
    @JsonProperty("UOM1")
    private String UOM1;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("Quantity")
    private BigDecimal Quantity;

    /**
     * 金额
     */
    @ExcelProperty(value = "金额")
    @JsonProperty("SubSumValue")
    private BigDecimal SubSumValue;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    @JsonProperty("VprodId")
    private Long VprodId;

    /**
     * 退税率
     */
    @ExcelProperty(value = "退税率")
    @JsonProperty("DTRA")
    private BigDecimal DTRA;

    /**
     * 增税率
     */
    @ExcelProperty(value = "增税率")
    @JsonProperty("ATR")
    private BigDecimal ATR;

    /**
     * 商品属性1
     */
    @ExcelProperty(value = "商品属性1")
    @JsonProperty("RefNo1")
    private String RefNo1;

    /**
     * 商品属性2
     */
    @ExcelProperty(value = "商品属性2")
    @JsonProperty("RefNo2")
    private String RefNo2;

    /**
     * 合同号
     */
    @ExcelProperty(value = "合同号")
    @JsonProperty("ContractNo")
    private String ContractNo;

    /**
     * 出口定单号
     */
    @ExcelProperty(value = "出口定单号")
    @JsonProperty("OrderNo")
    private String OrderNo;

    /**
     * 应开票金额
     */
    @ExcelProperty(value = "应开票金额")
    @JsonProperty("bgybamount")
    private BigDecimal bgybamount;

    /**
     * 报关美金
     */
    @ExcelProperty(value = "报关美金")
    @JsonProperty("bgusdamount")
    private BigDecimal bgusdamount;

    /**
     * 买断价
     */
    @ExcelProperty(value = "买断价")
    @JsonProperty("jsrate")
    private BigDecimal jsrate;

    /**
     * 差额
     */
    @ExcelProperty(value = "差额")
    @JsonProperty("Piece")
    private BigDecimal Piece;

    /**
     * 不含税金额
     */
    private BigDecimal jinebhs;

    /**
     * 税额
     */
    private BigDecimal shui;


    /**
     * 交货日期
     */
    private String jiaohuoriqi;


}
