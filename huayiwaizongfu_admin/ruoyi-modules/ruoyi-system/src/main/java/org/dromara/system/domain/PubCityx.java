package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 城市信息对象 Pub_CityX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("Pub_CityX")
public class PubCityx extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 城市id
     */
    @TableField("CityID")
    private Long CityID;

    /**
     * 城市中文名
     */
    @TableField("CityName")
    private String CityName;

    /**
     * 城市英文名
     */
    @TableField("CityName_e")
    private String citynameE;

    /**
     * 州/省id
     */
    @TableField("StateID")
    private Long StateID;

    /**
     * 国家id
     */
    @TableField("CountryID")
    private Long CountryID;

    /**
     * 洲id
     */
    @TableField("ContinentID")
    private Long ContinentID;

    /**
     * 城市代码1
     */
    @TableField("CityCode1")
    private String CityCode1;

    /**
     * 城市代码2
     */
    @TableField("CityCode2")
    private String CityCode2;

    /**
     * $column.columnComment
     */
    @TableField("control")
    private String control;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;




}
