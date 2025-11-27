package org.dromara.system.modules.tax.refund.domain.dto;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ts_jxhw对象 ts_jxhw
 *
 * @author xy
 * @date 2025-05-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ts_jxhw")
public class TsJxhw extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 企业海关代码
     */
    @TableField("cocode")
    private String cocode;

    /**
     * 企业社会信用统一代码
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 申报年月
     */
    @TableField("sbym")
    private String sbym;

    /**
     * 申报批次
     */
    @TableField("sbpc")
    private String sbpc;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    @TableField("relno")
    private String relno;

    /**
     * 序号
     */
    @TableField("xh")
    private String xh;

    /**
     * 出口发票号
     */
    @TableField("invno")
    private String invno;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    @TableField("invmid")
    private Integer invmid;

    /**
     * 发票代码
     */
    @TableField("fpdm")
    private String fpdm;

    /**
     * 发票号码
     */
    @TableField("fpno")
    private String fpno;

    /**
     * 进货凭证号
     */
    @TableField("poinvno")
    private String poinvno;

    /**
     * 税种(V：增值税；C：消费税）
     */
    @TableField("sz")
    private String sz;

    /**
     * 凭证种类名称(02：增值税专用发票；04：海关进口增值税专用缴款书；05：海关进口消费税专用缴款书；06：出口货物消费税专用缴款书；07：出口货物消费税专用缴款书分割单；08：税收专用缴款书）
     */
    @TableField("pingzfl")
    private String pingzfl;

    /**
     * 开票日期
     */
    @TableField("kpdate")
    private LocalDateTime kpdate;

    /**
     * 供货方纳税人识别号
     */
    @TableField("gftaxno")
    private String gftaxno;

    /**
     * 出口商品代码
     */
    @TableField("taxcode")
    private String taxcode;

    /**
     * 商品名称
     */
    @TableField("taxname")
    private String taxname;

    /**
     * 计量单位
     */
    @TableField("unit")
    private String unit;

    /**
     * 数量
     */
    @TableField("qty")
    private BigDecimal qty;

    /**
     * 计税金额
     */
    @TableField("amt")
    private BigDecimal amt;

    /**
     * 征税率（%）
     */
    @TableField("sl")
    private BigDecimal sl;

    /**
     * 退税率（%）
     */
    @TableField("tsl")
    private BigDecimal tsl;

    /**
     * 可退税额
     */
    @TableField("ts_amt")
    private BigDecimal tsAmt;

    /**
     * 备注
     */
    @TableField("notes")
    private String notes;

    /**
     * 默认空
     */
    @TableField("zyfp")
    private String zyfp;

    /**
     * 核销的出口商品美元离岸价
     */
    @TableField("hx_amt")
    private BigDecimal hxAmt;

    /**
     * 出口报关单商品项号
     */
    @TableField("gno")
    private String gno;

    /**
     * 进项发票商品项号
     */
    @TableField("detailno")
    private Integer detailno;

    /**
     * 实际申报年月
     */
    @TableField("sbym1")
    private String sbym1;


}
