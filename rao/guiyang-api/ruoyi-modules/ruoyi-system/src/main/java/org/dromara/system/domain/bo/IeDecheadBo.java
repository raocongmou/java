package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeDechead;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 进出口报关单业务对象 ie_dechead
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeDechead.class, reverseConvertGenerate = false)
public class IeDecheadBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 报关单号
     */
    @NotBlank(message = "报关单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryId;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String consno;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String consName;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long employeeid;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 单证员
     */
    @NotNull(message = "单证员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long invid;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 状态
     */
    @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String docstatus;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String noteS;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date invoicedate;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sealno;

    /**
     * 匹配
     */
    @NotNull(message = "匹配不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long matchflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date matchdate;

    /**
     * 确认
     */
    @NotNull(message = "确认不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long confirm;

    /**
     * 确认人
     */
    @NotNull(message = "确认人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long confirmid;

    /**
     * 确认日期
     */
    @NotNull(message = "确认日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date confirmdate;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long relaseid;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date relasedate;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long statusflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hxflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rzflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long taxflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sbflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date crdate;



}
