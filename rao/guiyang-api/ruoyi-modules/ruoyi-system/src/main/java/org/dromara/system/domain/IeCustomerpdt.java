package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 商品准入对象 ie_customerpdt
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_customerpdt")
public class IeCustomerpdt extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;
    /**
     * 所属用户id
     */
    @TableField("custid")
    private Long custid;

    /**
     * 海关编码
     */
    @TableField("hscode")
    private String hscode;

    /**
     * 中文品名
     */
    @TableField("pdtnamec")
    private String pdtnamec;

    /**
     * 英文品名
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 货源地
     */
    @TableField("district")
    private String district;

    /**
     * 唛头
     */
    @TableField("shipmark")
    private String shipmark;

    /**
     * 申报要素
     */
    @TableField("sbys")
    private String sbys;

    /**
     * 第一法定单位
     */
    @TableField("unit1")
    private String unit1;

    /**
     * 第二法定单位
     */
    @TableField("unit2")
    private String unit2;

    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 退税率
     */
    @TableField("dtra")
    private BigDecimal dtra;



    /**
     * 受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理
     */
    @TableField("shouliStatus")
    private String shouliStatus;

    /**
     * 受理日期
     */
    @TableField("shouliDate")
    private Date shouliDate;

    /**
     * 提交状态 N 未提交 Y 已提交
     */
    @TableField("tijiaoStatus")
    private String tijiaoStatus;

    /**
     * 提交日期
     */
    @TableField("tijiaoDate")
    private Date tijiaoDate;

    /**
     * 退回不予受理原因
     */
    @TableField("denymsg1")
    private String denymsg1;

    /**
     * 货源地编码
     */
    @TableField("districtcode")
    private String districtcode;

    @TableField("createtime")
    private Date createtime;


}
