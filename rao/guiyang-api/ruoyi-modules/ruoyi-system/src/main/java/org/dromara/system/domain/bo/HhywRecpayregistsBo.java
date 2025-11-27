package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywRecpayregists;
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

/**
 * 收款登记业务对象 hhyw_recpayregists
 *
 * @author Xsx
 * @date 2025-08-19
 */
@Data
@AutoMapper(target = HhywRecpayregists.class, reverseConvertGenerate = false)
public class HhywRecpayregistsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 收款编号
     */
    @NotBlank(message = "收款编号不能为空", groups = { EditGroup.class })
    private String rano;

    /**
     * 付款公司编号
     */
    @NotBlank(message = "付款公司编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String paymentcono;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long docentry;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 财务确认标记
     */
    @NotBlank(message = "财务确认标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private String comform;

    /**
     * 财务确认日期
     */
    @NotNull(message = "财务确认日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date recdate;

    /**
     * 确认人ID
     */
    @NotNull(message = "确认人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long acctorid;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 系统日期
     */
    @NotNull(message = "系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    /**
     * 付款公司名
     */
    @NotBlank(message = "付款公司名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String paymentco;

    /**
     * 收款类型
     */
    @NotBlank(message = "收款类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String raclass;

    /**
     * 收款日期
     */
    @NotNull(message = "收款日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date recievedate;

    /**
     * 原币金额
     */
    //@NotNull(message = "原币金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntfeesum;

    /**
     * 收款方式
     */
    @NotBlank(message = "收款方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String paymode;

    /**
     * 收款银行
     */
    @NotBlank(message = "收款银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankname1;

    /**
     * 折RMB汇率
     */
    @NotBlank(message = "折RMB汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 制单人
     */
    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 收款账号
     */
    @NotBlank(message = "收款账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String acountno1;

    /**
     * 金额CNY
     */
    @NotNull(message = "金额CNY不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntfeeasum;

    /**
     * 制作日期
     */
    @NotNull(message = "制作日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date issuedate;

    /**
     * 业务员
     */
    private  Integer saleperson;
    private String orderno;
    private String itemtype;
    private String salepersonname;
    private String empname;
    private String employeeName;
    private String recemployeeid;
    private BigDecimal beginTotalamntfeesum;
    private BigDecimal endTotalamntfeesum;
    /**
     * 领用状态：1=已完成，0=未完成
     */
    private String statusFlag;


}
