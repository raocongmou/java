package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 用户属性对象 HR_Table3X
 *
 * @author Xsx
 * @date 2025-02-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("HR_Table3X")
public class HrTable3x extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableField("RefID")
    private Long RefID;

    /**
     * 分类
     */
    @TableField("RefObj")
    private String RefObj;

    /**
     * 编码值
     */
    @TableField("RefValueCode")
    private String RefValueCode;

    /**
     * 英文
     */
    @TableField("RefValue_e")
    private String refvalueE;

    /**
     * 中文
     */
    @TableField("RefValue")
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
     * 是否使用
     */
    @TableField("used")
    private Long used;




}
