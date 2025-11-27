package org.dromara.system.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.HhywProtocolloc;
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

/**
 * 协议相关信息存储业务对象 hhyw_protocolloc
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Data
@AutoMapper(target = HhywProtocolloc.class, reverseConvertGenerate = false)
public class HhywProtocollocBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 协议号
     */
    @NotBlank(message = "协议号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 公司简称，下拉选择框，有统一调用窗口
     */
    @NotBlank(message = "公司简称，下拉选择框，有统一调用窗口不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 保证金率
     */
    @NotNull(message = "保证金率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bzrate;

    /**
     * 保证金率-开始
     */
    private BigDecimal beginBzrate;


    /**
     * 保证金率-结束
     */
    private BigDecimal endBzrate;

    /**
     * 生效起始日期
     */
    @NotNull(message = "生效起始日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date validdate1;

    /**
     * 部门，根据选择的合作方返回对应的部门，不可编辑
     */
    @NotNull(message = "部门，根据选择的合作方返回对应的部门，不可编辑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 单据生成日期
     */
    @NotNull(message = "单据生成日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    /**
     * 审批人
     */
    @NotNull(message = "审批人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditorid;

    /**
     * 审批日期
     */
    @NotNull(message = "审批日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date auditdate;

    /**
     * 扩展字段
     */
    @NotBlank(message = "扩展字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * 扩展字段
     */
    @NotBlank(message = "扩展字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno2;

    /**
     * 扩展字段
     */
    @NotBlank(message = "扩展字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno3;

    /**
     * 扩展字段
     */
    @NotNull(message = "扩展字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 扩展字段
     */
    @NotNull(message = "扩展字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 扩展字段
     */
    @NotNull(message = "扩展字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * 协议币种，下拉币种选择框，默认USD
     */
    @NotBlank(message = "协议币种，下拉币种选择框，默认USD不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 合作方编码，下拉选择框，有统一调用接口
     */
    @NotNull(message = "合作方编码，下拉选择框，有统一调用接口不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 手续费方式，0 表示费率，1 表示金额
     */
    @NotNull(message = "手续费方式，0 表示费率，1 表示金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long feetype;

    /**
     * 手续费率
     */
    @NotNull(message = "手续费率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feerate;

    /**
     * 手续费率-开始
     */
    private BigDecimal beginFeerate;


    /**
     * 手续费率-结束
     */
    private BigDecimal endFeerate;

    /**
     * 手续费金额
     */
//    @NotNull(message = "手续费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal fee;

    /**
     * 手续费金额-开始
     */
    private BigDecimal beginFee;


    /**
     * 手续费金额-结束
     */
    private BigDecimal endFee;
    /**
     * 生效终止日期
     */
    @NotNull(message = "生效终止日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date validdate2;

    /**
     * 业务员，根据选择的合作方返回对应的业务员，不可编辑
     */
    @NotNull(message = "业务员，根据选择的合作方返回对应的业务员，不可编辑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 制单人，默认当前登录人不可编辑
     */
    @NotNull(message = "制单人，默认当前登录人不可编辑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 制单日期，默认当前日期不可编辑
     */
    @NotNull(message = "制单日期，默认当前日期不可编辑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date inputdate;

    /**
     * 制单日期-开始
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginInputdate;


    /**
     * 制单日期-结束
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endInputdate;

    /**
     * 协议金额
     */
    @NotNull(message = "协议金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount1;

    /**
     * 协议金额-开始
     */
    private BigDecimal beginAmount1;


    /**
     * 协议金额-结束
     */
    private BigDecimal endAmount1;

    /**
     * 签约日期，默认当前日期可编辑
     */
    @NotNull(message = "签约日期，默认当前日期可编辑不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date signdate;

    /**
     * 签约日期-开始
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginSigndate;


    /**
     * 签约日期-结束
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endSigndate;

    /**
     * 签约地点
     */
    @NotBlank(message = "签约地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String signsite;

    /**
     * 审批状态，不可编辑，新建默认D，即未申请审批
     */
    @NotBlank(message = "审批状态，不可编辑，新建默认D，即未申请审批不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditstatus;

    /**
     * 主要商品
     */
    @NotBlank(message = "主要商品不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mainproduct;

    /**
     * 业务员姓名
     */
    private String employeename;

    /**
     * 当前日期
     */
    private Date currentDate;

    /**
     * 查询同意的状态（Y,Y1,Y2）
     */
    private String aduitY;

    /**
     * 当前日期状态key
     */
    private String currentDateKey;
}
