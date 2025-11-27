package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 国内市名称对象 Pub_CityX_New
 *
 * @author Xsx
 * @date 2025-06-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("Pub_CityX_New")
public class PubCityxNew extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 市地区id
     */
    @TableField("CityID")
    private Long CityID;

    /**
     * 市区名称
     */
    @TableField("CityName")
    private String CityName;

    /**
     * 省id
     */
    @TableField("StateID")
    private Long StateID;




}
