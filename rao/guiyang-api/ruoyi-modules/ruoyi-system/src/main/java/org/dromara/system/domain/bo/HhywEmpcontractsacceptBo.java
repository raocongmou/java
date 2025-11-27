package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywEmpcontractsaccept;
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
 * 进口订单受理申请受理业务对象 hhyw_empcontractsaccept
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@AutoMapper(target = HhywEmpcontractsaccept.class, reverseConvertGenerate = false)
public class HhywEmpcontractsacceptBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;


    //@NotBlank(message = "流水号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String serialNo;

   // @NotBlank(message = "合作方订单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String empOrderNo;

    //@NotBlank(message = "外商合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custrefNo;

   // @NotNull(message = "合作方编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeId;

   // @NotBlank(message = "供货商编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custNo;

    //@NotBlank(message = "供货商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String coNamee;

   // @NotBlank(message = "贸易国编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countryCode;

   // @NotBlank(message = "贸易国名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countryName;

    //@NotBlank(message = "合作协议号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolNo;

    //@NotNull(message = "部门ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptId;

   // @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    //@NotBlank(message = "合作方级别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String partnerLevel;

    //@NotNull(message = "签约日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date signDate;

    //@NotBlank(message = "签约地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String signsite;

    //@NotBlank(message = "付款方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String payTerm;

    //@NotBlank(message = "付款期限不能为空", groups = { AddGroup.class, EditGroup.class })
    private String expectDays;

    //@NotNull(message = "最晚开证/付款期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lcDate;

    //@NotNull(message = "最晚装船期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date lastShipdate;

    //@NotBlank(message = "价格条款不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvTerm;

    //@NotBlank(message = "价格条款港口不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dlvPort;

    //@NotBlank(message = "提货方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contractType;

   // @NotNull(message = "预计到单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date rcvordDate;

    //@NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyCode;

    //@NotNull(message = "汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchRate;

    //@NotNull(message = "合同金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalPrice;

    //@NotNull(message = "美元金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalPricea;

    //@NotNull(message = "合同总数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalQuantity;

    //@NotNull(message = "手续费方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long feeType;

    //@NotNull(message = "手续费率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal feeRate;

    //@NotNull(message = "手续费金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal fee;

    //@NotNull(message = "保证金比例不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bzRate;

   // @NotNull(message = "业务员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperSon;

    //@NotNull(message = "制单人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empId;

    //@NotNull(message = "制单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date orderDate;

    //@NotBlank(message = "受理状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    //@NotNull(message = "开证标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kzFlag;

    //@NotNull(message = "到单标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ddFlag;

    //@NotNull(message = "入库标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rkFlag;

    //@NotBlank(message = "备注信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reMark;

    //@NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Long empOrderSid;

    //@NotNull(message = "入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkQuantity;

    //@NotNull(message = "入库金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkAmount;

   // @NotNull(message = "系统时间", groups = { AddGroup.class, EditGroup.class })
    private Date sysDate;

    //@NotBlank(message = "分批不能为空", groups = { AddGroup.class, EditGroup.class })
    private String partialshipMent;

    //@NotBlank(message = "转运不能为空", groups = { AddGroup.class, EditGroup.class })
    private String transhipMent;

    private Integer submitFlag;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /** 受理状态（如：待受理、已受理、不予受理） */
    private String acceptStatus;

    /** 受理日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date acceptDate;

    /** 退回不予受理原因 */
    private String rejectReason;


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
    private Date beginOrderDate;

    /**
     * 制单日期结束
     */
    private Date endOrderDate;

    /**
     * 签约日期开始
     */
    private Date beginSignDate;

    /**
     * 签约日期结束
     */
    private Date endSignDate;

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
     * 进口订单ID
     */
    private Long impordersid;

    /**
     * 受理状态码
     */
    private Integer acceptStatusCode;
    private String tenantId;
}
