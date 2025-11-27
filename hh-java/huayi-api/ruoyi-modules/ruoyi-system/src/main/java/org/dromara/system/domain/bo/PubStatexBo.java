package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.PubStatex;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 公共州/省业务对象 Pub_StateX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Data
@AutoMapper(target = PubStatex.class, reverseConvertGenerate = false)
public class PubStatexBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 州/省id
     */
    @NotNull(message = "州/省id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long StateID;

    /**
     * 州/省名称
     */
    @NotBlank(message = "州/省名称不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonProperty("stateName")
    private String stateName;

    /**
     * 州/省英文名称
     */
    @NotBlank(message = "州/省英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String statenameE;

    /**
     * 国家id
     */
    @NotNull(message = "国家id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long CountryID;


    /**
     * 洲id
     */
    @NotNull(message = "洲id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ContinentID;

    /**
     * 状态码
     */
    @NotBlank(message = "状态码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Statecode;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String control;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;



}
