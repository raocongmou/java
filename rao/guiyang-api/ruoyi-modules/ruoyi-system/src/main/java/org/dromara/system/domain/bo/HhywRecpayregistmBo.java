package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 收款登记明细业务对象 hhyw_recpayregistm
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@AutoMapper(target = HhywRecpayregistm.class, reverseConvertGenerate = false)
public class HhywRecpayregistmBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 分类
     */
    @NotBlank(message = "分类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control;

    /**
     * 收款项目
     */
    @NotBlank(message = "收款项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemtype;

    /**
     * 收款金额
     */
    @NotNull(message = "收款金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntfeesum;

    /**
     * 进口订单号
     */
    @NotBlank(message = "进口订单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 合作方编码
     */
    @NotBlank(message = "合作方编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wtCode;

    /**
     * 合作方名称
     */
    @NotBlank(message = "合作方名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wtName;

    /**
     * 录入人
     */
    @NotNull(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 确认日期
     */
    @NotNull(message = "确认日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date condate;

    /**
     * 确认人
     */
    @NotNull(message = "确认人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long conperson;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long recmid;

    /**
     * 主表记录ID
     */
    @NotNull(message = "主表记录ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long docentry;

    /**
     * 收款单号
     */
    @NotBlank(message = "收款单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rano;

    /**
     * 业务单据类型
     */
    @NotBlank(message = "业务单据类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 进口定单ID
     */
    @NotNull(message = "进口定单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordersid;

    /**
     * 收款金额CNY
     */
    @NotNull(message = "收款金额CNY不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntfeeasum;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String comment;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer saleperson;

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
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * 扩展字符
     */
    @NotBlank(message = "扩展字符	不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * 系统日期
     */
    @NotNull(message = "系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    /** * 币种（从合同表自动带出） */ private String currencycode;
    /** * 公司简称（从合同表自动带出） */ private String conamejc;

    private Integer employeeid;
    private String employeeNo;



}
