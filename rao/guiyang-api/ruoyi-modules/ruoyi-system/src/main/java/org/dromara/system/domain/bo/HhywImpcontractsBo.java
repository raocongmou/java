package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.HhywImpcontracts;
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
 * 进口订单主业务对象 hhyw_impcontracts
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@AutoMapper(target = HhywImpcontracts.class, reverseConvertGenerate = false)
public class HhywImpcontractsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 定单号
     */
    @NotBlank(message = "定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 外商合同号
     */
//    @NotBlank(message = "外商合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custrefno;

    /**
     * 合作方编码
     */
    // @NotNull(message = "合作方编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 供货商编码
     */
    @NotBlank(message = "供货商编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 供货商名称
     */
    @NotBlank(message = "供货商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * 贸易国编码
     */
//    @NotBlank(message = "贸易国编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrycode;

    /**
     * 贸易国名称
     */
//    @NotBlank(message = "贸易国名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countryname;

    /**
     * 合作协议
     */
    @NotBlank(message = "合作协议不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 部门
     */
    // @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 公司简称
     */
//    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 合作方级别
     */
//    @NotBlank(message = "合作方级别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String partnerlevel;

    /**
     * 签约日期
     */
    // @NotNull(message = "签约日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date signdate;

    /**
     * 签约地点
     */
//    @NotBlank(message = "签约地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String signsite;

    /**
     * 付款方式
     */
    @NotBlank(message = "付款方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payterm;

    /**
     * 付款期限
     */
    @NotBlank(message = "付款期限不能为空", groups = { AddGroup.class, EditGroup.class })
    private String expectdays;

    /**
     * 最晚开证/付款期
     */
    // @NotNull(message = "最晚开证/付款期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lcdate;

    /**
     * 最晚装船期
     */
    // @NotNull(message = "最晚装船期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lastshipdate;

    /**
     * 价格条款
     */
    @NotBlank(message = "价格条款不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @NotBlank(message = "价格条款港口不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvport;

    /**
     * 提货方式，收款放货、信用放货
     */
    @NotBlank(message = "提货方式，收款放货、信用放货不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contracttype;

    /**
     * 预计到单日期
     */
    // @NotNull(message = "预计到单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date rcvorddate;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 汇率（美元）
     */
    // @NotNull(message = "汇率（美元）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 合同金额
     */
    // @NotNull(message = "合同金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalprice;

    /**
     * 美元金额，汇率（美元）*合同金额
     */
    // @NotNull(message = "美元金额，汇率（美元）*合同金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalpricea;

    /**
     * 合同数量
     */
    // @NotNull(message = "合同数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalquantity;

    /**
     * 手续费方式
     */
    // @NotNull(message = "手续费方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long feetype;

    /**
     * 手续费率%
     */
    // @NotNull(message = "手续费率%不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feerate;

    /**
     * 手续费金额
     */
    // @NotNull(message = "手续费金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal fee;

    /**
     * 保证金比例
     */
    // @NotNull(message = "保证金比例不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bzrate;

    /**
     * 业务员
     */
    // @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 制单人
     */
    // @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 制作日期
     */
    // @NotNull(message = "制作日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date orderdate;

    /**
     * 执行状态，U 正常 C 执行完毕 S 终止 新增默认C
     */
//    @NotBlank(message = "执行状态，U 正常 C 执行完毕 S 终止 新增默认C不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 开证标记，0 为开证 1 已开证
     */
    // @NotNull(message = "开证标记，0 为开证 1 已开证不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kzFlag;

    /**
     * 到单标记，0 未到单 1 部分到单 2 全部到单
     */
    // @NotNull(message = "到单标记，0 未到单 1 部分到单 2 全部到单不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ddFlag;

    /**
     * 入库标记，0 未入库 1 部分入库 2 全部入库
     */
    // @NotNull(message = "入库标记，0 未入库 1 部分入库 2 全部入库不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rkFlag;

    /**
     * 备注
     */
//    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 审批状态
     */
//    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditstatus;

    /**
     * 订单ID
     */
    // @NotNull(message = "订单ID不能为空", groups = { EditGroup.class })
    private Long impordersid;

    /**
     * 审批人ID
     */
    // @NotNull(message = "审批人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditorid;

    /**
     * 审批日期
     */
    // @NotNull(message = "审批日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date auditdate;

    /**
     * 入库数量
     */
    // @NotNull(message = "入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkquantity;

    /**
     * 入库金额
     */
    // @NotNull(message = "入库金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkAmount;

    /**
     * 系统日期
     */
    // @NotNull(message = "系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    /**
     * 分批
     */
    private String partialshipment;

    /**
     * 转运
     */
    private String transhipment;


    /**
     * 保证金率开始
     */
    private BigDecimal beginBzrate;

    /**
     * 保证金率结束
     */
    private BigDecimal endBzrate;

    /**
     * 手续费率开始
     */
    private BigDecimal beginFeerate;

    /**
     * 手续费率结束
     */
    private BigDecimal endFeerate;

    /**
     * 合同金额开始
     */
    private BigDecimal beginTotalprice;

    /**
     * 合同金额结束
     */
    private BigDecimal endTotalprice;

    /**
     * 制单日期开始
     */
    private String beginOrderdate;

    /**
     * 制单日期结束
     */
    private String endOrderdate;

    /**
     * 签约日期开始
     */
    private String beginSigndate;

    /**
     * 签约日期结束
     */
    private String endSigndate;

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
     * 受理订单主键ID
     */
    private Long empOrderSid;

    /**
     * 租户id
     */
    private String tenantId;
}
