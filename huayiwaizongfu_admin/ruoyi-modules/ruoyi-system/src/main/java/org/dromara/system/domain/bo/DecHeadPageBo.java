package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * 报关单分页查询对象 dec_head
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
public class DecHeadPageBo {
    /**
     * 发票号
     */
    @TableField("ie_dechead.invoiceno")
    private String invoiceno;
    /**
     * 申报日期
     */
    @TableField("dec_head.ddate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date ddateStart;
    /**
     * 申报日期
     */
    @TableField("dec_head.ddate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date ddateEnd;
    /**
     * 进出口日期
     */
    @TableField("dec_head.iEDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date iEDateStart;
    /**
     * 进出口日期
     */
    @TableField("dec_head.iEDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date iEDateEnd;
    /**
     * 确认日期
     */
    @TableField("ie_dechead.confirmdate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date confirmdateStart;
    /**
     * 确认日期
     */
    @TableField("ie_dechead.confirmdate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date confirmdateEnd;
    /**
     * 预录入单日期
     */
    @TableField("IE_INVOICES.InvTakeOverDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date invTakeOverDateStart;
    /**
     * 预录入单日期
     */
    @TableField("IE_INVOICES.InvTakeOverDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date invTakeOverDateEnd;
    /**
     * 报关单号
     */
    @TableField("dec_head.entryId")
    private String entryId;
    /**
     * 统一编号
     */
    @TableField("dec_head.seqNo")
    private String seqNo;
    /**
     * 提单号
     */
    @TableField("dec_head.billNo")
    private String billNo;
    /**
     * 合同号
     */
    @TableField("dec_head.contrNo")
    private String contrNo;
    /**
     * 匹配 0：未匹配；1：一致；2：有差异
     */
    @TableField("ie_dechead.matchflag")
    private Long matchflag;
    /**
     * 状态 报关单状态，代码表 t_codes表的codeobj = 'docstatus'
     */
    @TableField("ie_dechead.docstatus")
    private String docstatus;
    /**
     * 业务员 与hr_employeex表的employeeid对应，显示hr_employeex表的employeename
     */
    @TableField("ie_dechead.employeeid")
    private Long employeeid;
    /**
     * 境内收发货人名称(公司简称) 来源于v_conamejc，表里保存到的是公司的海关代码，显示公司的中文名称
     */
    @TableField("dec_head.tradeCode")
    private String tradeCode;
    /**
     * 单证员 与hr_employeex表的employeeid对应，显示hr_employeex表的employeename
     */
    @TableField("ie_dechead.empid")
    private Long empid;
    /**
     * 预录入单单证已交接
     */
    @TableField("IE_INVOICES.isInvTakeOver")
    private String isInvTakeOver;
    /**
     * 进出口类别
     */
    @TableField("dec_head.iEFlag")
    private String iEFlag;
    /**
     * 公司简称
     */
    private String tradeShortName;
    /**
     * 公司简称
     */
    private List<String> tradeShortNames;
}
