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
 * 进出口报关单对象 ie_dechead
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_dechead")
public class IeDechead extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *  
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * 报关单号
     */
    @TableField("entry_id")
    private String entryId;

    /**
     *  
     */
    @TableField("consno")
    private String consno;

    /**
     *  
     */
    @TableField("consName")
    private String consName;

    /**
     *  
     */
    @TableField("protocolno")
    private String protocolno;

    /**
     * 业务员
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 单证员
     */
    @TableField("empid")
    private Long empid;

    /**
     *  
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     *  
     */
    @TableField("invid")
    private Long invid;

    /**
     *  
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 状态
     */
    @TableField("docstatus")
    private String docstatus;

    /**
     *  
     */
    @TableField("note_s")
    private String noteS;

    /**
     *  
     */
    @TableField("invoicedate")
    private Date invoicedate;

    /**
     *  
     */
    @TableField("sealno")
    private String sealno;

    /**
     * 匹配
     */
    @TableField("matchflag")
    private Long matchflag;

    /**
     *  
     */
    @TableField("matchdate")
    private Date matchdate;

    /**
     * 确认
     */
    @TableField("confirm")
    private Long confirm;

    /**
     * 确认人
     */
    @TableField("confirmid")
    private Long confirmid;

    /**
     * 确认日期
     */
    @TableField("confirmdate")
    private Date confirmdate;

    /**
     *  
     */
    @TableField("relaseid")
    private Long relaseid;

    /**
     *  
     */
    @TableField("relasedate")
    private Date relasedate;

    /**
     *  
     */
    @TableField("statusflag")
    private Long statusflag;

    /**
     *  
     */
    @TableField("hxflag")
    private Long hxflag;

    /**
     *  
     */
    @TableField("rzflag")
    private Long rzflag;

    /**
     *  
     */
    @TableField("taxflag")
    private Long taxflag;

    /**
     *  
     */
    @TableField("sbflag")
    private Long sbflag;

    /**
     *  
     */
    @TableField("crdate")
    private Date crdate;




}
