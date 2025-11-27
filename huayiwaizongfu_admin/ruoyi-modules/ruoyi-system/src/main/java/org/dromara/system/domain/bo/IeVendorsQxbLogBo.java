package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsQxbLog;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 变更记录业务对象 ie_vendors_qxb_log
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@AutoMapper(target = IeVendorsQxbLog.class, reverseConvertGenerate = false)
public class IeVendorsQxbLogBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long logid;

    /**
     * 所属运输公司名称（中）
     */
    @NotBlank(message = "所属运输公司名称（中）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 变更时间
     */
    @NotNull(message = "变更时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date changeDate;

    /**
     * 变更类型
     */
    @NotBlank(message = "变更类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeType;

    /**
     * 监控维度
     */
    @NotBlank(message = "监控维度不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeTablename;

    /**
     * 变更字段
     */
    @NotBlank(message = "变更字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeFields;

    /**
     * 变更前内容
     */
    @NotBlank(message = "变更前内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeBefore;

    /**
     * 变更后内容
     */
    @NotBlank(message = "变更后内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeAfter;

    /**
     * 创建时间
     */
    private Date insertDate;

    /**
     * 已阅标识
     */
    private Long readflag;

    /**
     * 阅读时间
     */
    private Date readdate;

    /**
     * 阅读人
     */
    private Long readman;


    private String eid;



}
