package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeJesuanPoinvoice;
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
 * 结算单开票信息业务对象 ie_jesuan_poinvoice
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@AutoMapper(target = IeJesuanPoinvoice.class, reverseConvertGenerate = false)
public class IeJesuanPoinvoiceBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long MID;

    /**
     * 结算单主键
     */
    @NotNull(message = "结算单主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long SID;

    /**
     * 开票信息编号
     */
    @NotBlank(message = "开票信息编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String poinvoiceno;

    /**
     * 开票时间
     */
    @NotNull(message = "开票时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date invoicedate;

    /**
     * 开票公司
     */
    @NotBlank(message = "开票公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * 商品编码
     */
    @NotBlank(message = "商品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtcodec;

    /**
     * 金额
     */
    @NotNull(message = "金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal noteamount;

    /**
     * 退税率
     */
    @NotNull(message = "退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtra;

    /**
     * 增税率
     */
    @NotNull(message = "增税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 其他费用
     */
    @NotNull(message = "其他费用不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal otherrate;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String note;



}
