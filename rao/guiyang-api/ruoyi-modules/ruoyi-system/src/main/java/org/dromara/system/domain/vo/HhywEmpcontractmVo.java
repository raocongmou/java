package org.dromara.system.domain.vo;

import org.dromara.system.domain.HhywEmpcontractm;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 进口订单受理商品明细视图对象 hhyw_empcontractm
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywEmpcontractm.class)
public class HhywEmpcontractmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("empOrdermId")
    private Long empOrdermId;

    /**
     * 流水号
     */
    @ExcelProperty(value = "流水号")
    @JsonProperty("serialNo")
    private String serialNo;

    /**
     * 商品ID
     */
    @ExcelProperty(value = "商品ID")
    @JsonProperty("pdtId")
    private Long pdtId;

    /**
     * 产品号
     */
    @ExcelProperty(value = "产品号")
    @JsonProperty("pdtNo1")
    private String pdtNo1;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("pdtCodec")
    private String pdtCodec;

    /**
     * 中文品名
     */
    @ExcelProperty(value = "中文品名")
    @JsonProperty("pdtNamec")
    private String pdtNamec;

    /**
     * 英文品名
     */
    @ExcelProperty(value = "英文品名")
    @JsonProperty("pdtNamee")
    private String pdtNamee;

    /**
     * 规格
     */
    @ExcelProperty(value = "规格")
    @JsonProperty("spec")
    private String spec;

    /**
     * 单位
     */
    @ExcelProperty(value = "单位")
    @JsonProperty("uom")
    private String uom;

    /**
     * 单价
     */
    @ExcelProperty(value = "单价")
    @JsonProperty("unitPrice")
    private BigDecimal unitPrice;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * 金额
     */
    @ExcelProperty(value = "金额")
    @JsonProperty("subPrice")
    private BigDecimal subPrice;

    /**
     * 溢装
     */
    @ExcelProperty(value = "溢装")
    @JsonProperty("overAge")
    private BigDecimal overAge;

    /**
     * 短装
     */
    @ExcelProperty(value = "短装")
    @JsonProperty("shortAge")
    private BigDecimal shortAge;

    /**
     * 装运港
     */
    @ExcelProperty(value = "装运港")
    @JsonProperty("portShipping")
    private String portShipping;

    /**
     * 目的港
     */
    @ExcelProperty(value = "目的港")
    @JsonProperty("portDestination")
    private String portDestination;

    /**
     * 开证情况
     */
    @ExcelProperty(value = "开证情况")
    @JsonProperty("kzFlag")
    private Long kzFlag;

    /**
     * 到单情况
     */
    @ExcelProperty(value = "到单情况")
    @JsonProperty("ddFlag")
    private Long ddFlag;

    /**
     * 入库情况
     */
    @ExcelProperty(value = "入库情况")
    @JsonProperty("rkFlag")
    private Long rkFlag;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("reMark")
    private String reMark;



    /**
     * 包装单位
     */
    @ExcelProperty(value = "包装单位")
    @JsonProperty("uom1")
    private String uom1;

    /**
     * 包装转换比
     */
    @ExcelProperty(value = "包装转换比")
    @JsonProperty("amountps")
    private BigDecimal amountps;

    /**
     * 美元单价
     */
    @ExcelProperty(value = "美元单价")
    @JsonProperty("unitPricea")
    private BigDecimal unitPricea;

    /**
     * 美元金额
     */
    @ExcelProperty(value = "美元金额")
    @JsonProperty("subPricea")
    private BigDecimal subPricea;

    /**
     * 体积
     */
    @ExcelProperty(value = "体积")
    @JsonProperty("volume")
    private BigDecimal volume;

    /**
     * 毛重
     */
    @ExcelProperty(value = "毛重")
    @JsonProperty("grossWeight")
    private BigDecimal grossWeight;

    /**
     * 净重
     */
    @ExcelProperty(value = "净重")
    @JsonProperty("netWeight")
    private BigDecimal netWeight;

    /**
     * 体积单位
     */
    @ExcelProperty(value = "体积单位")
    @JsonProperty("volumeUom")
    private String volumeUom;

    /**
     * 重量单位
     */
    @ExcelProperty(value = "重量单位")
    @JsonProperty("weightUom")
    private String weightUom;

    /**
     * 增税率
     */
    @ExcelProperty(value = "增税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 退税率
     */
    @ExcelProperty(value = "退税率")
    @JsonProperty("dtra")
    private BigDecimal dtra;

    /**
     * 关税税率
     */
    @ExcelProperty(value = "关税税率")
    @JsonProperty("trcst")
    private BigDecimal trcst;

    /**
     * 消费增税率
     */
    @ExcelProperty(value = "消费增税率")
    @JsonProperty("trc")
    private BigDecimal trc;

    /**
     * 消费退税率
     */
    @ExcelProperty(value = "消费退税率")
    @JsonProperty("dtrc")
    private BigDecimal dtrc;

    /**
     * 件数
     */
    @ExcelProperty(value = "件数")
    @JsonProperty("pieces")
    private BigDecimal pieces;

    /**
     * 到单数量
     */
    @ExcelProperty(value = "到单数量")
    @JsonProperty("ddSl")
    private BigDecimal ddSl;

    /**
     * 到单数量（未确认）
     */
    @ExcelProperty(value = "到单数量", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "未=确认")
    @JsonProperty("ddSl1")
    private BigDecimal ddSl1;

    /**
     * 入库数量
     */
    @ExcelProperty(value = "入库数量")
    @JsonProperty("rkSl")
    private BigDecimal rkSl;

    /**
     * 入库数量（未确认）
     */
    @ExcelProperty(value = "入库数量", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "未=确认")
    @JsonProperty("rkSl1")
    private BigDecimal rkSl1;

    /**
     * 开证数量
     */
    @ExcelProperty(value = "开证数量")
    @JsonProperty("kzSl")
    private BigDecimal kzSl;

    /**
     * 合
     */
    @ExcelProperty(value = "合")
    @JsonProperty("empOrderNo")
    private String empOrderNo;



    /**
     * 预定数量
     */
    @ExcelProperty(value = "预定数量")
    @JsonProperty("yd_sl")
    private BigDecimal ydSl;

    /**
     * 预定数量未确认
     */
    @ExcelProperty(value = "预定数量未确认")
    @JsonProperty("yd_sl1")
    private BigDecimal ydSl1;

    /**
     * 补货数量
     */
    @ExcelProperty(value = "补货数量")
    @JsonProperty("bh_sl")
    private BigDecimal bhSl;

    /**
     * 在途数量
     */
    @ExcelProperty(value = "在途数量")
    @JsonProperty("zt_sl")
    private BigDecimal ztSl;

    /**
     * 可预定数量
     */
    @ExcelProperty(value = "可预定数量")
    @JsonProperty("kyd_sl")
    private BigDecimal kydSl;

    /**
     * 入库金额
     */
    @ExcelProperty(value = "入库金额")
    @JsonProperty("rk_amount")
    private BigDecimal rkAmount;

    /**
     * 入库金额未确认
     */
    @ExcelProperty(value = "入库金额未确认")
    @JsonProperty("rk_amount1")
    private BigDecimal rkAmount1;

    /**
     * 订单ID
     */
    @ExcelProperty(value = "订单ID")
    @JsonProperty("empOrderSid")
    private String empOrderSid;

    /**
     * 扩展标记1
     */
    @ExcelProperty(value = "扩展标记1")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展标记2
     */
    @ExcelProperty(value = "扩展标记2")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展标记3
     */
    @ExcelProperty(value = "扩展标记3")
    @JsonProperty("flag3")
    private Long flag3;


}
