package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.core.validate.QueryGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @TableName v_invoices_jd
 */
@TableName(value ="v_invoices_jd")
@EqualsAndHashCode(callSuper = true)
@Data
public class VInvoicesJdBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 预录入单单证已交接
     */
    @NotBlank(message = "交接标识不能为空",groups = { EditGroup.class })
    private String isInvTakeOver;

    /**
     * 预录入单单证交接日期
     */
    private Date InvTakeOverDate;

    /**
     * 接收人
     */
    private Long InvTakeOverMan;


    /**
     * 预录入单财务已交接
     */
    @NotBlank(message = "财务交接标识不能为空",groups = { QueryGroup.class })
    private String isFinTakeOver;

    /**
     * 预录入单财务接收人
     */
    private Integer FinTakeOverMan;

    /**
     * 预录入单财务交接日期
     */
    private Date FinTakeOverDate;


    /**
     * 发票号
     */
//    @NotBlank(message = "发票号不能为空",groups = { EditGroup.class })
    private String InvoiceNo;

    /**
     * 内部号码
     */
    private String ConfirmNo;

    /**
     * 出口合同号
     */
    private String ContractNo;

    /**
     * 公司名 境外客户
     */
    private String CoNameE;



    /**
     * 发票金额
     */
    private Double TotalPrice;

    /**
     * 美元金额
     */
    private Double TotalPriceA;


    /**
     * 预计收汇日期
     */
    private Date JHDATE1;


    /**
     * 已收汇金额
     */
    private BigDecimal Recamount;


    /**
     * 制作日期
     */
    private Date InvoiceDate;

    /**
     * 客户
     */
    private Long EmployeeId;


    /**
     * 审批状态
     */
    private String AUDITSTATU;


    /**
     * 执行状态
     */
    private String STATUS;


    /**
     * 公司简称
     */
    private String conamejc;

    /**
     * 自增索引键
     */
    @Positive(message = "invsid不能为空",groups = { EditGroup.class ,QueryGroup.class })
    private Long invsid;


    private String OrderNo;

    /****  以下是搜索字段  *****/

    /**
     * 发票外币金额开始
     */
    private Double beginTotalPriceA;
    /**
     * 发票外币金额结束
     */
    private Double endTotalPriceA;



}
