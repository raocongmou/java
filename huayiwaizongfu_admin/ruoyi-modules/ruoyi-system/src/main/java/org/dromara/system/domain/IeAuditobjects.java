package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName IE_AuditObjectS
 */
@TableName(value ="IE_AuditObjectS")
@Data
public class IeAuditobjects implements Serializable {
    /**
     * 
     */
    @TableId(value = "Pkid", type = IdType.AUTO)
    private Integer pkid;

    /**
     * 
     */
    @TableField(value = "ObjectNo")
    private String objectno;

    /**
     * 
     */
    @TableField(value = "ObjectName")
    private String objectname;

    /**
     * 
     */
    @TableField(value = "MappingObjectNo")
    private String mappingobjectno;

    /**
     * 
     */
    @TableField(value = "SortOrder")
    private Integer sortorder;

    /**
     * 
     */
    @TableField(value = "UseFlag")
    private Integer useflag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}