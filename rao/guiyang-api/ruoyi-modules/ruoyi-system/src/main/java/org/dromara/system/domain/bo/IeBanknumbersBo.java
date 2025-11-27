package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeBanknumbers;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;

/**
 * 开户行业务对象 ie_banknumbers
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Data
@AutoMapper(target = IeBanknumbers.class, reverseConvertGenerate = false)
public class IeBanknumbersBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long pkid;

    /**
     * 开户行
     */
    @NotBlank(message = "开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankname;

    /**
     * 联行号
     */
    @NotBlank(message = "联行号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String banknum;

    /**
     * 录入时间
     */
    @NotNull(message = "录入时间不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date inputdate;

    /**
     * 录入人
     */
    @NotNull(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 是否使用 0是 1否
     */
    @NotNull(message = "是否使用 0是 1否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long useflag;



}
