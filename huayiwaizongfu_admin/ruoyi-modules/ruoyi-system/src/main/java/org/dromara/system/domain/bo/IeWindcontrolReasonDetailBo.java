package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeWindcontrolReasonDetail;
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
 * 风控事由明细业务对象 ie_windcontrol_reason_detail
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@AutoMapper(target = IeWindcontrolReasonDetail.class, reverseConvertGenerate = false)
public class IeWindcontrolReasonDetailBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long pkid;

    /**
     * 风控单ID
     */
    private Long docid;

    /**
     * 风控事由id
     */
    private Long fpkid;

    /**
     * 项目
     */
    @NotBlank(message = "项目不能为空", groups = { AddGroup.class, EditGroup.class })
    private String item;

    /**
     * 关联单
     */
    @NotBlank(message = "关联单不能为空", groups = { AddGroup.class, EditGroup.class })
    private String docno;

    /**
     * 勾选（0/1)，默认0
     */
    @NotNull(message = "勾选（0/1)，默认0不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 默认0
     */
    @NotNull(message = "默认0不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 新建时的系统日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date sysdate;



}
