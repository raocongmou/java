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
 * 单据打印对象 ie_invoice_attach1pending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_invoice_attach1pending")
public class IeInvoiceAttach1pending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "attchid",type = IdType.AUTO)
    private Long attchid;

    /**
     * 出口单证号
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 单据类型
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 份数
     */
    @TableField("docno")
    private String docno;

    /**
     * 份数
     */
    @TableField("refdocno")
    private String refdocno;

    /**
     * 制单日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     *
     */
    @TableField("issuedate")
    private Date issuedate;

    /**
     *
     */
    @TableField("approvdate")
    private Date approvdate;

    /**
     *
     */
    @TableField("objchar1")
    private String objchar1;

    /**
     *
     */
    @TableField("objchar2")
    private String objchar2;

    /**
     *
     */
    @TableField("objchar3")
    private String objchar3;

    /**
     *
     */
    @TableField("objchar4")
    private String objchar4;

    /**
     *
     */
    @TableField("objchar5")
    private String objchar5;

    /**
     *
     */
    @TableField("objchar6")
    private String objchar6;

    /**
     *
     */
    @TableField("objnum1")
    private BigDecimal objnum1;

    /**
     *
     */
    @TableField("objnum2")
    private BigDecimal objnum2;

    /**
     *
     */
    @TableField("objnum3")
    private BigDecimal objnum3;

    /**
     *
     */
    @TableField("contrl")
    private String contrl;

    /**
     *
     */
    @TableField("objtchar7")
    private String objtchar7;

    /**
     *
     */
    @TableField("objtchar8")
    private String objtchar8;

    /**
     * 附加内容
     */
    @TableField("ObjText")
    private String ObjText;

    /**
     * 题头
     */
    @TableField("TitleName")
    private String TitleName;

    /**
     * 对应的invoice主键
     */
    @TableField("uniqueid")
    private Long uniqueid;




}
