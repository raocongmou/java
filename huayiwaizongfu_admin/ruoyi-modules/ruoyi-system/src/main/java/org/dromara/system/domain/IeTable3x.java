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
 * SQLservice数据字典对象 IE_Table3X
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_Table3X")
public class IeTable3x extends MyBaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "RefID", type = IdType.AUTO)
    private Long RefID;

    /**
     * 字典类型
     */
    @TableField(value = "RefObj")
    private String RefObj;

    /**
     * 字典类型编码
     */
    @TableField(value = "RefValueCode")
    private String RefValueCode;

    /**
     * 字典类型英文值
     */
    @TableField(value = "RefValue_e")
    private String refvalueE;

    /**
     * 字典类型中文值
     */
    @TableField(value = "RefValue")
    private String RefValue;

    /**
     * $column.columnComment
     */
    @TableField("AcceleKey")
    private String AcceleKey;

    /**
     * $column.columnComment
     */
    @TableField("OccurTimes")
    private Long OccurTimes;

    /**
     * $column.columnComment
     */
    @TableField("UOMs")
    private String UOMs;

    /**
     * $column.columnComment
     */
    @TableField("AcctCode")
    private String AcctCode;




}
