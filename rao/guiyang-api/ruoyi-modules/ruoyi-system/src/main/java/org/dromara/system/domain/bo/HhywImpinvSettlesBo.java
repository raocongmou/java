package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.HhywImpinvSettles;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;
import java.util.Map;

/**
 * 代理进口结算单主表业务对象 hhyw_impinv_settles
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@AutoMapper(target = HhywImpinvSettles.class, reverseConvertGenerate = false)
public class HhywImpinvSettlesBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 结算单号
     */
    @NotBlank(message = "结算单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settleno;

    /**
     * 结算日期
     */
    private Date docdate;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 部门ID
     */
    @NotNull(message = "部门ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 合作方ID
     */
    @NotNull(message = "合作方ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 业务员ID
     */
    @NotNull(message = "业务员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 制单人ID
     */
    @NotNull(message = "制单人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 合作协议号
     */
    @NotBlank(message = "合作协议号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 供货商编码
     */
    @NotBlank(message = "供货商编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String vendorno;

    /**
     * 供货商名称
     */
    @NotBlank(message = "供货商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String vendorname;

    /**
     * 贸易类型编码
     */
    @NotBlank(message = "贸易类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ordertypeno;

    /**
     * 贸易类型名称
     */
    @NotBlank(message = "贸易类型名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ordertype;

    /**
     * 币别
     */
    @NotBlank(message = "币别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 开证兑CNY汇率
     */
    @NotNull(message = "开证兑CNY汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate1;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate2;

    /**
     * 审批状态
     */
    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditstatus;

    /**
     * 审批人ID
     */
    @NotNull(message = "审批人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditorid;

    /**
     * 审批日期
     */

    private Date auditdate;

    /**
     * 进口定单金额（原币）
     */
    @NotNull(message = "进口定单金额（原币）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount1;

    /**
     * 开证金额（原币）合计
     */
    @NotNull(message = "开证金额（原币）合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount2;

    /**
     * 到单金额（原币）合计
     */
    @NotNull(message = "到单金额（原币）合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount3;

    /**
     * 付汇金额（原币）合计
     */
    @NotNull(message = "付汇金额（原币）合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount4;

    /**
     * 付汇金额CNY合计
     */
    @NotNull(message = "付汇金额CNY合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount5;

    /**
     * 收款金额
     */
    @NotNull(message = "收款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount6;

    /**
     * 手续费金额
     */
    @NotNull(message = "手续费金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount7;

    /**
     * 需支付金额
     */
    @NotNull(message = "需支付金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount8;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount9;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount10;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount11;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount12;

    /**
     * 进口增值税
     */
    @NotNull(message = "进口增值税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal taxamount1;

    /**
     * 进口关税
     */
    @NotNull(message = "进口关税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal taxamount2;

    /**
     * 消费税
     */
    @NotNull(message = "消费税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal taxamount3;

    /**
     * 增值税率
     */
    @NotNull(message = "增值税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accounttype;

    /**
     * 手续费率
     */
    @NotNull(message = "手续费率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feerate;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String memo;

    /**
     * 进口定单号
     */
    @NotNull(message = "进口定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long docid;

    /**
     * 进口定单ID
     */
    @NotBlank(message = "进口定单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String docno;

    /**
     * 开票方式
     */
    @NotBlank(message = "开票方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String basetype;

    /**
     * 外商合同号
     */
    @NotBlank(message = "外商合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 制单日期
     */

    private Date setdate;

    /**
     * 系统时间
     */

    private Date sysdate;

    /**
     * 已付金额
     */
    private BigDecimal feeamount;


    /**
     * 结算金额
     */
    private BigDecimal jsamount;

    /**
     * 费用合计
     */
    private BigDecimal fyamount;

    /**
     * 应收金额
     */
    private BigDecimal ysje;



    /**
     * 付款金额
     */
    private BigDecimal fkje;

    private String tenantId;
}


