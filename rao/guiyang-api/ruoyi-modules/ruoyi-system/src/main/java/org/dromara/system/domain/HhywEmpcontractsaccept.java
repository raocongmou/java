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
 * 进口订单受理申请受理对象 hhyw_empcontractsaccept
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_empcontractsaccept")
public class HhywEmpcontractsaccept extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 流水号
     */
    @TableField("serialNo")
    private String serialNo;

    /**
     * 合作方订单号
     */
    @TableField("emporderno")
    private String empOrderNo;

    /**
     * 外商合同号
     */
    @TableField("custrefno")
    private String custrefNo;

    /**
     * 合作方编码
     */
    @TableField("employeeid")
    private Long employeeId;

    /**
     * 供货商编码
     */
    @TableField("custno")
    private String custNo;

    /**
     * 供货商名称
     */
    @TableField("conamee")
    private String coNamee;

    /**
     * 贸易国编码
     */
    @TableField("countrycode")
    private String countryCode;

    /**
     * 贸易国名称
     */
    @TableField("countryname")
    private String countryName;

    /**
     * 合作协议号
     */
    @TableField("protocolno")
    private String protocolNo;

    /**
     * 部门ID
     */
    @TableField("deptid")
    private Long deptId;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 合作方级别
     */
    @TableField("partnerlevel")
    private String partnerLevel;

    /**
     * 签约日期
     */
    @TableField("signdate")
    private Date signDate;

    /**
     * 签约地点
     */
    @TableField("signsite")
    private String signsite;

    /**
     * 付款方式
     */
    @TableField("payterm")
    private String payTerm;

    /**
     * 付款期限
     */
    @TableField("expectdays")
    private String expectDays;

    /**
     * 最晚开证/付款期
     */
    @TableField("lcdate")
    private Date lcDate;

    /**
     * 最晚装船期
     */
    @TableField("lastshipdate")
    private Date lastShipdate;

    /**
     * 价格条款
     */
    @TableField("dlvterm")
    private String dlvTerm;

    /**
     * 价格条款港口
     */
    @TableField("dlvport")
    private String dlvPort;

    /**
     * 提货方式（收款放货、信用放货）
     */
    @TableField("contracttype")
    private String contractType;

    /**
     * 预计到单日期
     */
    @TableField("rcvorddate")
    private Date rcvordDate;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencyCode;

    /**
     * 汇率（美元）
     */
    @TableField("exchrate")
    private BigDecimal exchRate;

    /**
     * 合同金额（原币）
     */
    @TableField("totalprice")
    private BigDecimal totalPrice;

    /**
     * 美元金额 = 汇率 * 合同金额
     */
    @TableField("totalpricea")
    private BigDecimal totalPricea;

    /**
     * 合同总数量
     */
    @TableField("totalquantity")
    private BigDecimal totalQuantity;

    /**
     * 手续费方式
     */
    @TableField("feetype")
    private Long feeType;

    /**
     * 手续费率（%）
     */
    @TableField("feerate")
    private BigDecimal feeRate;

    /**
     * 手续费金额
     */
    @TableField("fee")
    private BigDecimal fee;

    /**
     * 保证金比例
     */
    @TableField("bzrate")
    private BigDecimal bzRate;

    /**
     * 业务员ID
     */
    @TableField("saleperson")
    private Long saleperSon;

    /**
     * 制单人ID
     */
    @TableField("empid")
    private Long empId;

    /**
     * 制单日期
     */
    @TableField("orderdate")
    private Date orderDate;

    /**
     * 受理状态（U 正常，C 执行完毕，S 终止）
     */
    @TableField("status")
    private String status;

    /**
     * 开证标记（0 为开证，1 已开证）
     */
    @TableField("kz_flag")
    private Long kzFlag;

    /**
     * 到单标记（0 未到单，1 部分到单，2 全部到单）
     */
    @TableField("dd_flag")
    private Long ddFlag;

    /**
     * 入库标记（0 未入库，1 部分入库，2 全部入库）
     */
    @TableField("rk_flag")
    private Long rkFlag;

    /**
     * 备注信息
     */
    @TableField("remark")
    private String reMark;

    /**
     *进口订单受理id
     */
    @TableId(value = "empordersid", type = IdType.AUTO)
    private Long empOrderSid;

    /**
     * 入库数量
     */
    @TableField("rkquantity")
    private BigDecimal rkQuantity;

    /**
     * 入库金额
     */
    @TableField("rk_amount")
    private BigDecimal rkAmount;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysDate;

    /**
     * 分批
     */
    @TableField("partialshipment")
    private String partialshipMent;

    /**
     * 转运
     */
    @TableField("transhipment")
    private String transhipMent;
    /**
     * 提交状态
     */
    @TableField("submit_flag")
    private Integer submitFlag;
    /**
     * 提交时间
     */
    @TableField("submit_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /**
     * 受理状态（如：待受理、已受理、不予受理）
     */
    @TableField("accept_status")
    private String acceptStatus;

    /**
     * 受理日期
     */
    @TableField("accept_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date acceptDate;

    /**
     * 退回不予受理原因
     */

    @TableField("reject_reason")
    private String rejectReason;

    /**
     * 租户id
     */
    @TableField("tenant_id")
    private String tenantId;


}
