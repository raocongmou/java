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
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Address;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ExchRate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPrice;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPriceA;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPriceNt;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TotalAmountW;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Status;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ManagNO;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Managdate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AuditStatu;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long GroupID;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UserCommit;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmpId;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date RPDate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Conform;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Conformdate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrla;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlb;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrlc;

    /**
     * Contrld
     */
    @NotBlank(message = "Contrld不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrld;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Objectno;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long posid;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long istakeover;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date takeoverdate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long takeoverman;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long istakeover1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date takeoverdate1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long takeoverman1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal qtysum;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String datafrom;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rzBelong;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date rzDatetime;



}
