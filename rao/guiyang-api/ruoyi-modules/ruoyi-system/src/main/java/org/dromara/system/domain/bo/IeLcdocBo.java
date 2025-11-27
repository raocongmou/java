package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.IeLcdoc;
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
 * 出口信用证业务对象 IE_LCDoc
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Data
@AutoMapper(target = IeLcdoc.class, reverseConvertGenerate = false)
public class IeLcdocBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信用证号
     */
    @NotBlank(message = "信用证号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String creditNo;

    /**
     * 通知编号
     */
    @NotBlank(message = "通知编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String noticeNo;

    /**
     *
     */
    private String custno;

    /**
     * 客户简称
     */
    @NotBlank(message = "客户简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * 开证日期
     */
    @NotNull(message = "开证日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date issueDate;

    /**
     * 有效日
     */
    @NotNull(message = "有效日不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date expdate;

    /**
     *
     */
    private String expadd;

    /**
     * 开证银行
     */
//    @NotBlank(message = "开证银行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String issuingBank;

    /**
     * 通知行
     */
    @NotBlank(message = "通知行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String negoBank;

    /**
     * 装运日期
     */
    @NotNull(message = "装运日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date lastShipDate;

    /**
     * 到期日期
     */
    @NotNull(message = "到期日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date recievedate;

    /**
     *
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date getdate;

    /**
     *
     */
    private String remark;

    /**
     * 业务员  合作方
     */
//    @NotNull(message = "合作方不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     *
     */
    private Long groupid;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     *
     */
    private Long empId;

    /**
     *
     */
    private String statusFlag;

    /**
     *
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date senddate;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencyCode;

    /**
     * 开证金额
     */
    @NotNull(message = "开证金额不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonProperty("lCAmount")
    private BigDecimal lCAmount;

    /**
     *
     */
    private String auditstaus;

    /**
     *
     */
    private Long auditor;

    /**
     *
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date auditdate;

    /**
     *
     */
    private Long ordersId;

    /**
     *
     */
    private String contrala;

    /**
     *
     */
    private String refNo;

    /**
     * 目的港
     */
    @NotBlank(message = "目的港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portDes;

    /**
     * 货物名称
     */
    @NotBlank(message = "货物名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtname;

    /**
     *
     */
    private String invoiceNo;

    /**
     *
     */
    private String billType;

    /**
     *
     */
    private String conamejc;

    /**
     *
     */
    private String bankNo;

    /**
     *
     */
    private String issuingAddr;

    /**
     * 申请人
     */
    private String applicant;

    /**
     *
     */
    private String expectDays;

    /**
     *
     */
    private String shortage;

    /**
     *
     */
    private String docDes;

    /**
     *
     */
    private String modifiedDes;

    /**
     *
     */
    private Long sendTimes;

    /**
     *
     */
    private String notifyFee;

    /**
     *
     */
    private String specialItem;

    /**
     *
     */
    private Long lyempid;

    /**
     *
     */
    private String lydeptno;

    /**
     *
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date lydatetime;

    /**
     *
     */
    private String orderno;

    private Double beginTotalLCAmount;
    private Double endTotalLCAmount;

}


