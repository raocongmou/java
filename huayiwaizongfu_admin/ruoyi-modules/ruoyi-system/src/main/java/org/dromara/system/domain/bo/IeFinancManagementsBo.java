package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeFinancManagements;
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
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.util.List;

/**
 * 融资管理主业务对象 ie_financ_managements
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeFinancManagements.class, reverseConvertGenerate = false)
public class IeFinancManagementsBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 融资编号
     */
    private String docno;

    /**
     * 还款状态（0：未还款；1：部分还款；2：全部还款）
     */
    private String paystatus;

    /**
     * 融资类型（XYZ：信用证融资；XB：信保融资；XY：信用融资）
     */
    private String finatype;


    /**
     * 融资日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startdate;

    /**
     * 融资日期-开始
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginStartdate;


    /**
     * 融资日期-结束
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endStartdate;

    /**
     * 到期日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date enddate;


    /**
     * 到期日期-开始
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginEnddate;


    /**
     * 到期日期-结束
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endEnddate;

    /**
     * 融资金额
     */
    private BigDecimal amount1;


    /**
     * 融资金额-开始
     */
    private BigDecimal beginAmount1;


    /**
     * 融资金额-结束
     */
    private BigDecimal endAmount1;

    /**
     * 融资月利率
     */
    private BigDecimal finamonrate;

    /**
     * 融资利息
     */
    private BigDecimal amount2;


    /**
     * 融资利息-开始
     */
    private BigDecimal beginAmount2;


    /**
     * 融资利息-结束
     */
    private BigDecimal endAmount2;

    /**
     * 融资本加息
     */
    private BigDecimal financingInterest;

    /**
     * 融资本加息-开始
     */
    private BigDecimal beginFinancingInterest;


    /**
     * 融资本加息-结束
     */
    private BigDecimal endFinancingInterest;


    /**
     * 还款金额
     */
    private BigDecimal payamount;


    /**
     * 还款利息
     */
    private BigDecimal payamtrest;

    /**
     * 还款本加息
     */
    private BigDecimal payamountInterest;


    /**
     * 还款本加息-开始
     */
    private BigDecimal beginPayamountInterest;


    /**
     * 还款本加息-结束
     */
    private BigDecimal endPayamountInterest;

    /**
     * 年化利率
     */
    private BigDecimal finayearrate;

    /**
     * 资金成本
     */
    private BigDecimal amount3;

    /**
     * 实际融资收益
     */
    private BigDecimal amount4;

    /**
     * 实际融资收益-开始
     */
    private BigDecimal beginAmount4;

    /**
     * 实际融资收益-结束
     */
    private BigDecimal endAmount4;

    /**
     * 业务员编码
     */
    private String employeeno;

    /**
     * 业务员
     */
    @NotNull(message = "合作方不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long employeeid;

    /**
     * 部门
     */
    private Long deptid;

    /**
     * 所属团队
     */
    private Long teamid;

    /**
     * 录入人
     */
    private Long empid;

    /**
     * 制单日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date docdate;

    /**
     * 制单日期-开始
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginDocdate;


    /**
     * 制单日期-结束
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endDocdate;

    /**
     * 审批状态
     */
    private String auditstatus;

    /**
     * 公司简称
     */
    private String conamejc;

    /**
     * 备注
     */
    private String remark;

    /**
     * 审批人
     */
    private Long auditman;

    /**
     * 审批日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditdate;

    /**
     * $column.columnComment
     */
    private String refno1;

    /**
     * $column.columnComment
     */
    private String refno2;

    /**
     * $column.columnComment
     */
    private String refno3;

    /**
     * $column.columnComment
     */
    private Long flag1;

    /**
     * $column.columnComment
     */
    private Long flag2;

    /**
     * $column.columnComment
     */
    private Long flag3;

    /**
     * $column.columnComment
     */
    private Long flag4;

    /**
     * $column.columnComment
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sysdate;


    /**
     * 还款日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paydate;


    /**
     * 还款日期-开始
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginPaydate;


    /**
     * 还款日期-结束
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endPaydate;

    private String sd01;

    private String iniQuerySyntax1;


    private BigDecimal beginPayamount;


    private BigDecimal endPayamount;


    private List<IeFinancManagementmBo> installItem;

    private List<IeFinancManagementmBo> updateItem;

    private List<Long> deleteItem;











}
