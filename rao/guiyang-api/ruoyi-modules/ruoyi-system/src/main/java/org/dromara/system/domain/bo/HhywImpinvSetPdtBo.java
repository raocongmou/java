package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywImpinvSetPdt;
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
 * 结算单进口商品表业务对象 hhyw_impinv_set_pdt
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@AutoMapper(target = HhywImpinvSetPdt.class, reverseConvertGenerate = false)
public class HhywImpinvSetPdtBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 主表ID
     */
    @NotNull(message = "主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long settleid;

    /**
     * 主表结算单号
     */
    @NotBlank(message = "主表结算单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String settleno;

    /**
     * 商品ID
     */
    @NotNull(message = "商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pdtid;

    /**
     * 商品编码
     */
    @NotBlank(message = "商品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtno1;

    /**
     * 商品中文名称
     */
    @NotBlank(message = "商品中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtname;

    /**
     * 商品英文名称
     */
    @NotBlank(message = "商品英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 商品规格
     */
    @NotBlank(message = "商品规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 单位
     */
    @NotBlank(message = "单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal quantity;

    /**
     * 单价
     */
    @NotNull(message = "单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal price;

    /**
     * 金额
     */
    @NotNull(message = "金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount;

    /**
     * 进口定单号
     */
    @NotBlank(message = "进口定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 进口定单明细ID
     */
    @NotNull(message = "进口定单明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordermid;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 增税率
     */
    @NotNull(message = "增税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 系统日期
     */
    @NotNull(message = "系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



}
