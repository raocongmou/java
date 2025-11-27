package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeCrmProductinfo;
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
 * 客户商品业务对象 ie_crm_productinfo
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Data
@AutoMapper(target = IeCrmProductinfo.class, reverseConvertGenerate = false)
public class IeCrmProductinfoBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long mid;

    /**
     * 客户编号
     */
    @NotBlank(message = "客户编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 商品编号 海关编号
     */
    @NotBlank(message = "商品编号 海关编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtcodeno;

    /**
     * 中文名
     */
    @NotBlank(message = "中文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamec;

    /**
     * 英文名
     */
    @NotBlank(message = "英文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 单价
     */
    @NotNull(message = "单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unitprice;

    /**
     * 商品大类
     */
    @NotBlank(message = "商品大类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtclass;

    /**
     * 审批标识 1是已审批
     */
    @NotBlank(message = "审批标识 1是已审批不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditflag;

    /**
     * 审批人
     */
    @NotNull(message = "审批人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditman;

    /**
     * 审批日期
     */
    @NotNull(message = "审批日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date auditdate;

    /**
     * 审批结果
     */
    @NotBlank(message = "审批结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditopinion;

    /**
     * 1
     */
    @NotBlank(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sbys;

    /**
     * 1
     */
    @NotBlank(message = "1不能为空", groups = { AddGroup.class, EditGroup.class })
    private String checkflag;
    /**
     * 这个是合作方编号
     */
    private String empno;

}
