package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 国家地区对象 Pub_CountryX
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("Pub_CountryX")
public class PubCountryx extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("CountryID")
    private Long CountryID;

    /**
     * 城市中文
     */
    @TableField("CountryName")
    private String CountryName;

    /**
     * 城市英文
     */
    @TableField("CountryName_e")
    private String countrynameE;

    /**
     * 编码
     */
    @TableField("CountryCode_E")
    private String countrycodeE;

    /**
     * 编码简写
     */
    @TableField("CountryCode_C")
    private String countrycodeC;

    /**
     * 自定义编码
     */
    @TableField("CustomNo")
    private String CustomNo;




}
