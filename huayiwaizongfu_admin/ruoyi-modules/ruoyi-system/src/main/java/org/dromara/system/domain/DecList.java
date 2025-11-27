package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 报关单商品对象 dec_list
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("dec_list")
public class DecList extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 统一编号
     */
    @TableField("seqno")
    private String seqno;

    /**
     * 报关单号
     */
    @TableField("entryId")
    private String entryId;

    /**
     * 商品序号
     */
    @TableField("gNo")
    private Long gNo;

    /**
     * 商品名称
     */
    @TableField("gName")
    private String gName;

    /**
     * 规格型号
     */
    @TableField("gModel")
    private String gModel;

    /**
     * 数量
     */
    @TableField("gQty")
    private Long gQty;

    /**
     * 单位
     */
    @TableField("gUnit")
    private String gUnit;

    /**
     * 商品编号
     */
    @TableField("codeTs")
    private String codeTs;

    /**
     * 第一法定数量
     */
    @TableField("firstQty")
    private Long firstQty;

    /**
     * 第一计量单位（法定单位）
     */
    @TableField("firstUnit")
    private String firstUnit;

    /**
     * 第二法定数量
     */
    @TableField("secondQty")
    private Long secondQty;

    /**
     * 第二法定单位
     */
    @TableField("secondUnit")
    private String secondUnit;

    /**
     * 成交币制
     */
    @TableField("tradeCurr")
    private String tradeCurr;

    /**
     * 工缴费
     */
    @TableField("workUsd")
    private BigDecimal workUsd;

    /**
     * 申报单价
     */
    @TableField("declPrice")
    private BigDecimal declPrice;

    /**
     * 申报总价
     */
    @TableField("declTotal")
    private BigDecimal declTotal;

    /**
     * 对于出口报关单，表体的originalCountry需要填目的国，destinationCountry填的是原产国。对于进口报关单，表体的originalCountry需要填原产国，destinationCountry填的是目的国。
     */
    @TableField("originCountry")
    private String originCountry;

    /**
     * 最终目的国（地区）
     */
    @TableField("destinationCountry")
    private String destinationCountry;

    /**
     * 征免方式
     */
    @TableField("dutyMode")
    private String dutyMode;

    /**
     * 归类标志
     */
    @TableField("classMark")
    private String classMark;

    /**
     *
     */
    @TableField("contrItem")
    private String contrItem;

    /**
     * 货号
     */
    @TableField("exgNo")
    private String exgNo;

    /**
     * 版本号
     */
    @TableField("exgVersion")
    private Long exgVersion;

    /**
     * 申报计量单位与法定单位比例因子
     */
    @TableField("factor")
    private Long factor;

    /**
     * 用途/生产厂家
     */
    @TableField("useTo")
    private String useTo;

    /**
     * 检验检疫编码
     */
    @TableField("ciqCode")
    private String ciqCode;

    /**
     *
     */
    @TableField("ciqName")
    private String ciqName;

    /**
     * 商品英文名称
     */
    @TableField("declGoodsEname")
    private String declGoodsEname;

    /**
     * 原产地区代码
     */
    @TableField("origPlaceCode")
    private String origPlaceCode;

    /**
     * 用途代码
     */
    @TableField("purpose")
    private String purpose;

    /**
     * 产品有效期
     */
    @TableField("prodValidDt")
    private String prodValidDt;

    /**
     * 产品保质期【质量保障的月数或天数】
     */
    @TableField("prodQgp")
    private String prodQgp;

    /**
     * 货物属性代码【声明本项货物的相关属性】
     */
    @TableField("goodsAttr")
    private String goodsAttr;

    /**
     * 成份/原料/组份【本项货物含有的成份或者货物原料,或化学品组份】
     */
    @TableField("stuff")
    private String stuff;

    /**
     * UN编码【危险品货物对应的《危险化学品目录》中的UN编码】
     */
    @TableField("unCode")
    private String unCode;

    /**
     * 目的地代码
     */
    @TableField("destCode")
    private String destCode;

    /**
     * 境内目的地/境内货源地(进口指境内目的地，出口指境内货源地)
     */
    @TableField("districtCode")
    private String districtCode;

    /**
     * 生产单位注册号(出口独有)
     */
    @TableField("mnufctrRegno")
    private String mnufctrRegno;

    /**
     * 生产单位名称（出口独有）
     */
    @TableField("mnufctrRegName")
    private String mnufctrRegName;

    /**
     * 非危险化学品
     */
    @TableField("noDangFlag")
    private String noDangFlag;

    /**
     * 危险品名称【危险品货物对应的《危险化学品目录》中的名称】
     */
    @TableField("dangName")
    private String dangName;

    /**
     * 危包类别
     */
    @TableField("dangPackType")
    private String dangPackType;

    /**
     * 危包规格
     */
    @TableField("dangPackSpec")
    private String dangPackSpec;

    /**
     * 境外生产企业名称
     */
    @TableField("engManEntCnm")
    private String engManEntCnm;

    /**
     *
     */
    @TableField("usdPrice")
    private BigDecimal usdPrice;

}
