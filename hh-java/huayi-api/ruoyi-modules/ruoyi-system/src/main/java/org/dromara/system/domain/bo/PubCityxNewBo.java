package org.dromara.system.domain.bo;

import org.dromara.system.domain.PubCityxNew;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 国内市名称业务对象 Pub_CityX_New
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Data
@AutoMapper(target = PubCityxNew.class, reverseConvertGenerate = false)
public class PubCityxNewBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 市地区id
     */
    @NotNull(message = "市地区id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long CityID;

    /**
     * 市区名称
     */
    @NotBlank(message = "市区名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CityName;

    /**
     * 省id
     */
    @NotNull(message = "省id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long StateID;



}
