package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.io.Serializable;

/**
 *
 * @TableName IE_AuditObjectS
 */
@DS("kingbase")
@EqualsAndHashCode(callSuper = true)
@TableName(value ="IE_AuditObjectS")
@Data
public class IeAuditobjects extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;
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

}
