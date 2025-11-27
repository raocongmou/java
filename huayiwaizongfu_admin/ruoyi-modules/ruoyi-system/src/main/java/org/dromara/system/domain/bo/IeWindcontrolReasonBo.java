package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeWindcontrolReason;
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
import java.util.List;

/**
 * 风控事由业务对象 ie_windcontrol_reason
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@AutoMapper(target = IeWindcontrolReason.class, reverseConvertGenerate = false)
public class IeWindcontrolReasonBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 风控事由id 主键（sequencename = ‘ie_wind_reasonid’）
     */
    private Long pkid;

    /**
     * 风控单ID
     */
    private Long fpkid;

    /**
     * 风控事由代码
     */
    @NotBlank(message = "风控事由代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String windcode;

    /**
     * 风控事由代码
     */
    @NotBlank(message = "风控事由代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String windreason;

    /**
     * 新建时的系统日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sysdate;



    /**
     * 新增风控事由明细
     */
    List<IeWindcontrolReasonDetailBo> ieWindcontrolReasonDetails;








}
