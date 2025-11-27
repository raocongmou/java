package org.dromara.system.domain.bo;

import org.dromara.system.domain.PubCityx;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;

/**
 * 城市信息业务对象 Pub_CityX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Data
@AutoMapper(target = PubCityx.class, reverseConvertGenerate = false)
public class PubCityxBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;



    private Long CityID;
    /**
     * 城市中文名
     */
    private String CityName;

    /**
     * 城市英文名
     */
    private String citynameE;

    /**
     * 州/省id
     */
    private Long StateID;

    /**
     * 国家id
     */
    private Long CountryID;

    /**
     * 洲id
     */
    private Long ContinentID;

    /**
     * 城市代码1
     */
    private String CityCode1;

    /**
     * 城市代码2
     */
    private String CityCode2;

    /**
     * 备注
     */
    private String remark;



}
