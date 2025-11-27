package org.dromara.system.domain.vo;

import org.dromara.system.domain.HhywImpcontractm;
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
 * 商品明细视图对象 hhyw_impcontractm
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpcontractm.class)
public class HhywImpcontractmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品iD
     */
    @ExcelProperty(value = "商品iD")
    @JsonProperty("pdtid")
    private Long pdtid;

    /**
     * 产品号
     */
    @ExcelProperty(value = "产品号")
    @JsonProperty("pdtno1")
    private String pdtno1;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("pdtcodec")
    private String pdtcodec;

    /**
     * 中文品名
     */
    @ExcelProperty(value = "中文品名")
    @JsonProperty("pdtnamec")
    private String pdtnamec;

    /**
     * 英文品名
     */
    @ExcelProperty(value = "英文品名")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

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
    @JsonProperty("unitprice")
    private BigDecimal unitprice;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * 剩余数量
     */
    @JsonProperty("balanceQuantity")
    private BigDecimal balanceQuantity;




    /**
     * 金额
     */
    @ExcelProperty(value = "金额")
    @JsonProperty("subprice")
    private BigDecimal subprice;

    /**
     * 溢装
     */
    @ExcelProperty(value = "溢装")
    @JsonProperty("overage")
    private BigDecimal overage;

    /**
     * 短装
     */
    @ExcelProperty(value = "短装")
    @JsonProperty("shortage")
    private BigDecimal shortage;

    /**
     * 装运港
     */
    @ExcelProperty(value = "装运港")
    @JsonProperty("portshipping")
    private String portshipping;

    /**
     * 目的港
     */
    @ExcelProperty(value = "目的港")
    @JsonProperty("portdestination")
    private String portdestination;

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
    @JsonProperty("remark")
    private String remark;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("ordermid")
    private Long ordermid;

    /**
     * 主表关联ID
     */
    @ExcelProperty(value = "主表关联ID")
    @JsonProperty("impordersid")
    private Long impordersid;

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
    @JsonProperty("unitpricea")
    private BigDecimal unitpricea;

    /**
     * 美元金额
     */
    @ExcelProperty(value = "美元金额")
    @JsonProperty("subpricea")
    private BigDecimal subpricea;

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
    @JsonProperty("grossweight")
    private BigDecimal grossweight;

    /**
     * 净重
     */
    @ExcelProperty(value = "净重")
    @JsonProperty("netweight")
    private BigDecimal netweight;

    /**
     * 体积单位
     */
    @ExcelProperty(value = "体积单位")
    @JsonProperty("volumeuom")
    private String volumeuom;

    /**
     * 重量单位
     */
    @ExcelProperty(value = "重量单位")
    @JsonProperty("weightuom")
    private String weightuom;

    /**
     * 增税率，
     */
    @ExcelProperty(value = "增税率，")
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
    @JsonProperty("dd_sl")
    private BigDecimal ddSl;

    /**
     * 到单数量
     */
    @ExcelProperty(value = "到单数量")
    @JsonProperty("dd_sl1")
    private BigDecimal ddSl1;

    /**
     * 入库数量
     */
    @ExcelProperty(value = "入库数量")
    @JsonProperty("rk_sl")
    private BigDecimal rkSl;

    /**
     * 入库数量
     */
    @ExcelProperty(value = "入库数量")
    @JsonProperty("rk_sl1")
    private BigDecimal rkSl1;

    /**
     * 开证数量
     */
    @ExcelProperty(value = "开证数量")
    @JsonProperty("kz_sl")
    private BigDecimal kzSl;

    /**
     * 进口定单号
     */
    @ExcelProperty(value = "进口定单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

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
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag3")
    private Long flag3;


}
