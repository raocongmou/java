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
import org.dromara.system.domain.IeExpressRegForms;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 国际快递登记业务对象 ie_express_reg_forms
 *
 * @author Xsx
 * @date 2025-02-03
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = IeExpressRegForms.class, reverseConvertGenerate = false)
public class IeExpressRegFormsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long pkid;

    /**
     * 单据号
     */
    private String docno;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 发票号码
     */
    @NotBlank(message = "发票号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * 寄单日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expressdate;

    /**
     * 快递单号
     */
    private String expressno;

    /**
     * 目的国编码
     */
    @NotBlank(message = "目的国编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrycode;

    /**
     * $column.columnComment
     */
    private String countrynamec;

    /**
     * 目的国名称
     */
    @NotBlank(message = "目的国名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrynamee;

    /**
     * 所寄物品
     */
    private String sendtype;

    /**
     * 收件人信息
     */
    private String recinfo;

    /**
     * 支付方式
     */
    private String paytype;

    /**
     * 是否收取服务费
     */
    private Long feeflag;

    /**
     * 服务费承担方式
     */
    private String feepayer;

    /**
     * 付款日
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date feedate;

    /**
     * 费用
     */
    private BigDecimal fee1;

    /**
     * $column.columnComment
     */
    private BigDecimal fee2;

    /**
     * $column.columnComment
     */
    private BigDecimal fee3;

    /**
     * 寄件渠道
     */
    private String expchannel;

    /**
     * 备注
     */
    private String remark;

    /**
     * 客户
     */
    @NotNull(message = "客户不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 业务员编码
     */
    @NotBlank(message = "业务员编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String employeeno;

    /**
     * 单证员
     */
    @NotNull(message = "单证员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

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
     * 制单日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date docdate;

    /**
     * $column.columnComment
     */
    private Date sysdate;

    /**
     * 费用范围区间
     */
    private BigDecimal beginTotalfee1;
    private BigDecimal endTotalfee1;

}
