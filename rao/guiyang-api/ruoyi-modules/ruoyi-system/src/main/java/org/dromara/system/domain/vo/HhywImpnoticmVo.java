package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpnoticm;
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
 * 商品明细表视图对象 hhyw_impnoticm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpnoticm.class)
public class HhywImpnoticmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品iD
     */
    @ExcelProperty(value = "商品iD")
    @JsonProperty("pdtid")
    private String pdtid;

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
     * 美元单价
     */
    @ExcelProperty(value = "美元单价")
    @JsonProperty("unitpricea")
    private BigDecimal unitpricea;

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
    @JsonProperty("subprice")
    private BigDecimal subprice;

    /**
     * 美元金额
     */
    @ExcelProperty(value = "美元金额")
    @JsonProperty("subpricea")
    private BigDecimal subpricea;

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
    private String kzFlag;

    /**
     * 到单情况
     */
    @ExcelProperty(value = "到单情况")
    @JsonProperty("ddFlag")
    private String ddFlag;

    /**
     * 入库情况
     */
    @ExcelProperty(value = "入库情况")
    @JsonProperty("rkFlag")
    private String rkFlag;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("comment")
    private String comment;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("impnoticmid")
    private Long impnoticmid;

    /**
     * 主表ID
     */
    @ExcelProperty(value = "主表ID")
    @JsonProperty("impnoticsid")
    private Long impnoticsid;

    /**
     * 包装转换比
     */
    @ExcelProperty(value = "包装转换比")
    @JsonProperty("amountps")
    private BigDecimal amountps;

    /**
     * 包装单位
     */
    @ExcelProperty(value = "包装单位")
    @JsonProperty("uom1")
    private String uom1;

    /**
     * 件数
     */
    @ExcelProperty(value = "件数")
    @JsonProperty("pieces")
    private BigDecimal pieces;

    /**
     * 体积
     */
    @ExcelProperty(value = "体积")
    @JsonProperty("volume")
    private BigDecimal volume;

    /**
     * 毛重

     */
    @ExcelProperty(value = "毛重 ")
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
     * 单据标识编码
     */
    @ExcelProperty(value = "单据标识编码")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 增值税率
     */
    @ExcelProperty(value = "增值税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 消费税率
     */
    @ExcelProperty(value = "消费税率")
    @JsonProperty("trc")
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @ExcelProperty(value = "关税税率")
    @JsonProperty("trcst")
    private BigDecimal trcst;

    /**
     * 增值税
     */
    @ExcelProperty(value = "增值税")
    @JsonProperty("atramount")
    private BigDecimal atramount;

    /**
     * 消费税率
     */
    @ExcelProperty(value = "消费税率")
    @JsonProperty("trcamount")
    private BigDecimal trcamount;

    /**
     * 关税税率
     */
    @ExcelProperty(value = "关税税率")
    @JsonProperty("trcstamount")
    private BigDecimal trcstamount;

    /**
     * 税额
     */
    @ExcelProperty(value = "税额")
    @JsonProperty("taxamount")
    private BigDecimal taxamount;

    /**
     * 装船期
     */
    @ExcelProperty(value = "装船期")
    @JsonProperty("shippingdate")
    private Date shippingdate;

    /**
     * 进口定单ID
     */
    @ExcelProperty(value = "进口定单ID")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 进口定单号
     */
    @ExcelProperty(value = "进口定单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 进口定单商品关联ID
     */
    @ExcelProperty(value = "进口定单商品关联ID")
    @JsonProperty("ordermid")
    private Long ordermid;

    /**
     * 不含税成本
     */
    @ExcelProperty(value = "不含税成本")
    @JsonProperty("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 含税成本
     */
    @ExcelProperty(value = "含税成本")
    @JsonProperty("hsdj")
    private BigDecimal hsdj;

    /**
     * 入库数量
     */
    @ExcelProperty(value = "入库数量")
    @JsonProperty("rk_sl")
    private BigDecimal rkSl;

    /**
     * 入库数量未确认
     */
    @ExcelProperty(value = "入库数量未确认")
    @JsonProperty("rk_sl1")
    private BigDecimal rkSl1;

    /**
     * 可入库数量
     */
    @ExcelProperty(value = "可入库数量")
    @JsonProperty("krk_sl")
    private BigDecimal krkSl;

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
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;

    private String impNoticNo;

    // 合计
    private BigDecimal sumquantity;


}
