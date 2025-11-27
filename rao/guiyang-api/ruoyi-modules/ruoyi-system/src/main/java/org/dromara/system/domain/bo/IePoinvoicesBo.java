package org.dromara.system.domain.bo;

import org.dromara.system.domain.IePoinvoices;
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
 * 采购发票登记业务对象 IE_PoinvoiceS
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Data
@AutoMapper(target = IePoinvoices.class, reverseConvertGenerate = false)
public class IePoinvoicesBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * POInvoiceNo
     */
    @NotBlank(message = "POInvoiceNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String POInvoiceNo;

    /**
     * POInvoiceLoc
     */
    @NotBlank(message = "POInvoiceLoc不能为空", groups = { AddGroup.class, EditGroup.class })
    private String POInvoiceLoc;

    /**
     * InvoiceDate
     */
    @NotNull(message = "InvoiceDate不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date InvoiceDate;

    /**
     * Issuedate
     */
    @NotNull(message = "Issuedate不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Issuedate;

    /**
     * InvoiceType
     */
    @NotBlank(message = "InvoiceType不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InvoiceType;

    /**
     * VendorNo
     */
    @NotBlank(message = "VendorNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorNo;

    /**
     * VendorId
     */
    @NotBlank(message = "VendorId不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorId;

    /**
     * CoNameE
     */
    @NotBlank(message = "CoNameE不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameE;

    /**
     * ReferenceNo
     */
    @NotBlank(message = "ReferenceNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ReferenceNo;

    /**
     * TaxNo
     */
    @NotBlank(message = "TaxNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TaxNo;

    /**
     * AccountNo
     */
    @NotBlank(message = "AccountNo不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AccountNo;

    /**
     * BankName
     */
    @NotBlank(message = "BankName不能为空", groups = { AddGroup.class, EditGroup.class })
    private String BankName;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Address;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ExchRate;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPrice;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPriceA;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPriceNt;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TotalAmountW;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Status;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ManagNO;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Managdate;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AuditStatu;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long GroupID;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UserCommit;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmpId;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date RPDate;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Conform;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Conformdate;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrla;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlb;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlc;

    /**
     * Contrld
     */
    @NotBlank(message = "Contrld不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrld;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Objectno;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long posid;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long istakeover;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date takeoverdate;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long takeoverman;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long istakeover1;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date takeoverdate1;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long takeoverman1;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal qtysum;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String datafrom;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rzBelong;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date rzDatetime;



}
