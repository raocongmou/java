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
 * 进口信用证对象 hhyw_impnotics
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impnotics")
public class HhywImpnotics extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 申请号
     */
    @TableField("ImpNoticNo")
    private String ImpNoticNo;

    /**
     * 进口定单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 供货商
     */
    @TableField("custno")
    private String custno;

    /**
     * 供货商英文
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 外商合同号
     */
    @TableField("reltvcontractno")
    private String reltvcontractno;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 合作方编码
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 合作方名称
     */
    @TableField("employeename")
    private String employeename;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 价格条款
     */
    @TableField("dlvterm")
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @TableField("dlvport")
    private String dlvport;

    /**
     * 付款方式
     */
    @TableField("payterm")
    private String payterm;

    /**
     * 付款期限
     */
    @TableField("expectdays")
    private String expectdays;

    /**
     * 起运国编码
     */
    @TableField("countrycode")
    private String countrycode;

    /**
     * 起运国中文名
     */
    @TableField("countrynamec")
    private String countrynamec;

    /**
     * 起运国英文名
     */
    @TableField("countrynamee")
    private String countrynamee;

    /**
     * 运输方式
     */
    @TableField("shipvia")
    private String shipvia;

    /**
     * 最晚装船期
     */
    @TableField("lastshipdate")
    private Date lastshipdate;

    /**
     * 分批
     */
    @TableField("partialshipment")
    private String partialshipment;

    /**
     * 转运
     */
    @TableField("transhipment")
    private String transhipment;

    /**
     * 装运港
     */
    @TableField("portshipping")
    private String portshipping;

    /**
     * 目的港
     */
    @TableField("portdesignation")
    private String portdesignation;

    /**
     * 进口口岸
     */
    @TableField("exptport")
    private String exptport;

    /**
     * 转运港
     */
    @TableField("transshipport")
    private String transshipport;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 汇率（美元）
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 合同金额
     */
    @TableField("totalprice")
    private BigDecimal totalprice;

    /**
     * 合同金额美金
     */
    @TableField("totalpricea")
    private BigDecimal totalpricea;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 业务员
     */
    @TableField("saleperson")
    private Long saleperson;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 制作日期
     */
    @TableField("inputdate")
    private Date inputdate;

    /**
     * 行记录ID
     */
    @TableId(value = "ImpNoticsId", type = IdType.AUTO)
    private Long ImpNoticsId;

    /**
     * 进口定单ID
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 单据类型
     */
    @TableField("Controlb")
    private String Controlb;

    /**
     * 审批人ID
     */
    @TableField("auditorid")
    private Long auditorid;

    /**
     * 审批时间
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 单据标识编号
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 折CNY汇率
     */
    @TableField("rmbexchrate")
    private BigDecimal rmbexchrate;

    /**
     * 入库标志
     */
    @TableField("rk_flag")
    private Long rkFlag;

    /**
     * 商品合计数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 扩展标记
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 扩展标记
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 扩展标记
     */
    @TableField("flag3")
    private Long flag3;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /** 贸易方式 */
    @TableField("ordertypeno")
    private String ordertypeno;

    /** 合作协议 */
    @TableField("protocolno")
    private String protocolno;

    /** 信用证号 */
    @TableField("creditno")
    private String creditno;

    /** 信用证金额 */
    @TableField("amount")
    private BigDecimal amount;

    /** 到单日期 */
    @TableField("issuedate")
    private Date issuedate;

    /** 全部到单 */
    @TableField("dd_flag")
    private String ddFlag;

    /** 付汇金额 */
    @TableField("payamount")
    private BigDecimal payamount;

    /** 付汇日期 */
    @TableField("paydate")
    private Date paydate;

    /** 提货方式 */
    @TableField("contracttype")
    private String contracttype;

    /** 提单号 */
    @TableField("retchar1")
    private String retchar1;

    /** 报关单号 */
    @TableField("custdecno")
    private String custdecno;

    /** 执行状态 */
    @TableField("status")
    private String status;

    /** 船名或车次 */
    @TableField("outvesselname")
    private String outvesselname;

    /** 到港日 */
    @TableField("stopdate")
    private Date stopdate;

    /** 完税标记 */
    @TableField("taxcompleteflag")
    private String taxcompleteflag;

    /** 完税日期 */
    @TableField("taxcompletedate")
    private Date taxcompletedate;

    /** 付汇完成标记 */
    @TableField("payflag")
    private String payflag;

    /** 实际付汇金额 */
    @TableField("actualpayamount")
    private BigDecimal actualpayamount;

    /** 实际付汇日期 */
    @TableField("actualpaydate")
    private Date actualpaydate;

    /** 承兑标记 */
    @TableField("acceptflag")
    private String acceptflag;

    /** 承兑日期 */
    @TableField("acceptdate")
    private Date acceptdate;

    /** 回填完成 */
    @TableField("conform")
    private String conform;

    /**
     * 租户id
     */
    @TableField("tenant_id")
    private String tenantId;



}
