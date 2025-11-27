package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 公共州/省对象 Pub_StateX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("Pub_StateX")
public class PubStatex extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 州/省id
     */
    @TableField("StateID")
    private Long StateID;

    /**
     * 州/省名称
     */
    @TableField("StateName")
    private String StateName;

    /**
     * 州/省英文名称
     */
    @TableField("StateName_e")
    private String statenameE;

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
     * 状态码
     */
    @TableField("Statecode")
    private String Statecode;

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
