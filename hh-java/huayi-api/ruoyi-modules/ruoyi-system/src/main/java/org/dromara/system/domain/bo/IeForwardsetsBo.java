package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeForwardsets;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 远期结汇业务对象 ie_forwardsets
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeForwardsets.class, reverseConvertGenerate = false)
public class IeForwardsetsBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 远结编号
     */
    private String docno;

    /**
     * 交割状态
     */
    private String setstatus;

    /**
     * 交割状态列表
     */
    private List<String> setstatusList;

    /**
     * 审批状态
     */
    private String auditstatus;

    /**
     * 审批状态列表
     */
    private List<String> auditstatusList;

    /**
     * 锁汇日期
     */
    @NotNull(message = "锁汇日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date lockdate;

    /**
     * 锁汇币种
     */
    @NotBlank(message = "锁汇币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lockcurrencycode;

    /**
     * 锁汇金额
     */
    @NotNull(message = "锁汇金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal lockamount;

    /**
     * 锁汇汇率
     */
    @NotNull(message = "锁汇汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal lockexchrate;

    /**
     * 保证金比例
     */
    @NotNull(message = "保证金比例不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal marginrate;

    /**
     * 保证金金额
     */
    @NotNull(message = "保证金金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal marginamount;

    /**
     * 到期类型
     */
    @NotBlank(message = "到期类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settype;

    /**
     * 到期起始日
     */
    @NotNull(message = "到期起始日不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sdate;

    /**
     * 到期终止日
     */
    @NotNull(message = "到期终止日不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date edate;

    /**
     * 远结类型
     */
    @NotBlank(message = "远结类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fartype;

    /**
     * 已交割金额
     */
    @NotNull(message = "已交割金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal payamount;

    /**
     * 已释放保证金金额
     */
    private BigDecimal marginrelamt;

    /**
     * 团队
     */
//    @NotNull(message = "团队不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long teamid;

    /**
     * 部门
     */
//    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 业务员
     */
    @NotNull(message = "合作方不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 制单人
     */
    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 业务员编码
     */
//    @NotBlank(message = "合作方编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String employeeno;

    /**
     * 制单日期
     */
    @NotNull(message = "制单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date docdate;

    /**
     * $column.columnComment
     */
    private BigDecimal amount1;

    /**
     * $column.columnComment
     */
    private BigDecimal amount2;

    /**
     * $column.columnComment
     */
    private BigDecimal amount3;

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
    private String remark;

    /**
     * $column.columnComment
     */
    private Long auditman;

    /**
     * $column.columnComment
     */
    private Date auditdate;

    /**
     * $column.columnComment
     */
    private Date sysdate;



    /**
     * 团队名称
     */
    private String deptTeam;

    List<IeSettlementsBo> settlementsList;

    private String empname;


    private String employeename;

    private String deptname;

    private String sd01;

    private String iniQuerySyntax1;


    private Long beginLockamount;

    private Long endLockamount;


    private Long beginMarginamount;

    private Long endMarginamount;







}
