package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywImpinvSetWare;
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
 * 结算单出入库信息业务对象 hhyw_impinv_set_ware
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@AutoMapper(target = HhywImpinvSetWare.class, reverseConvertGenerate = false)
public class HhywImpinvSetWareBo extends MyBaseEntity{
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
     * 出入库单字，入或者出
     */
    @NotBlank(message = "出入库单字，入或者出不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehsw;

    /**
     * 出入库单号
     */
    @NotNull(message = "出入库单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsno;

    /**
     * 出库单主表ID
     */
    @NotNull(message = "出库单主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsid;

    /**
     *  出库单明细ID
     */
    @NotNull(message = " 出库单明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsmid;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 汇率
     */
    @NotNull(message = "汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 原币金额
     */
    @NotNull(message = "原币金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount1;

    /**
     * CNY金额
     */
    @NotNull(message = "CNY金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount2;

    /**
     * 出入库日期
     */
    @NotNull(message = "出入库日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date waredate;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 往来编码
     */
    @NotBlank(message = "往来编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 往来名称
     */
    @NotBlank(message = "往来名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custname;

    /**
     * 仓库编码
     */
    @NotBlank(message = "仓库编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warelocno;

    /**
     * 仓库名称
     */
    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wareloc;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag;

    /**
     * 系统时间
     */
    @NotNull(message = "系统时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;

    /**
     *实入库数量
     */
    private BigDecimal srksl;

    /**
     * 出入库数量
     */
    private BigDecimal quantity;



}
