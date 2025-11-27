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
 * ckhw对象 ts_ckhw
 *
 * @author xy
 * @date 2025-05-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ts_ckhw")
public class TsCkhw extends MyBaseEntity {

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
     * 申报标识（0/1）  申报是1  撤销是0
     */
    @TableField("sb_flag")
    private Integer sbFlag;

    /**
     * 导入标识（默认0，暂时不用处理）
     */
    @TableField("imp_flag")
    private Integer impFlag;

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
     * 序号
     */
    @TableField("xh")
    private String xh;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    @TableField("relno")
    private String relno;

    /**
     * 出口货物报关单号（18位的报关单号+3位的流水号）
     */
    @TableField("bgd")
    private String bgd;

    /**
     * 代理出口货物证明号
     */
    @TableField("dlzm")
    private String dlzm;

    /**
     * 出口发票
     */
    @TableField("invno")
    private String invno;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    @TableField("invmid")
    private Long invmid;

    /**
     * 报关单商品项号
     */
    @TableField("gno")
    private String gno;

    /**
     * 出口日期
     */
    @TableField("expdate")
    private LocalDateTime expdate;

    /**
     * 出口商品代码
     */
    @TableField("taxcode")
    private String taxcode;

    /**
     * 出口商品名称
     */
    @TableField("taxname")
    private String taxname;

    /**
     * 计量单位
     */
    @TableField("unit")
    private String unit;

    /**
     * 申报商品代码
     */
    @TableField("sbcode")
    private String sbcode;

    /**
     * 申报商品名称
     */
    @TableField("sbname")
    private String sbname;

    /**
     * 出口数量
     */
    @TableField("qty")
    private BigDecimal qty;

    /**
     * 美元离岸价
     */
    @TableField("amt")
    private BigDecimal amt;

    /**
     * 退（免）税业务类型代码
     */
    @TableField("ywlxcode")
    private String ywlxcode;

    /**
     * 退（免）税业务类型
     */
    @TableField("ywlx")
    private String ywlx;

    /**
     * 备注
     */
    @TableField("notes")
    private String notes;

    /**
     * 退库标识（默认0，暂时不用）
     */
    @TableField("tk_flag")
    private Integer tkFlag;

    /**
     * 退库日期
     */
    @TableField("tk_date")
    private LocalDateTime tkDate;

    /**
     * 申报日期
     */
    @TableField("sb_date")
    private LocalDateTime sbDate;

    /**
     * 实际申报年月
     */
    @TableField("sbym1")
    private String sbym1;

    /**
     * 实际申报标识（0/1，默认0）
     */
    @TableField("sb_flag1")
    private Integer sbFlag1;

    /**
     * 实际申报日期
     */
    @TableField("sb_date1")
    private LocalDateTime sbDate1;

    /**
     * 申报人ID
     */
    @TableField("empid")
    private Long empid;

    /**
     * 申报人名称
     */
    @TableField(exist = false)
    private String empName;

    /**
     * 国内启运方式
     */
    @TableField("qyfs")
    private String qyfs;

    /**
     * 海关总署认证企业类型
     */
    @TableField("qylx")
    private String qylx;

    /**
     * 公司简称
     */
    @TableField(exist = false)
    private String conamejc;


}
