package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 条款对象 IE_LegalDoc
 *
 * @author Xsx
 * @date 2025-02-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_LegalDoc")
public class IeLegaldoc extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableField("LglDocId")
    private Long LglDocId;

    /**
     * $column.columnComment
     */
    @TableField("LglCode")
    private String LglCode;

    /**
     * $column.columnComment
     */
    @TableField("LglLang")
    private String LglLang;

    /**
     * $column.columnComment
     */
    @TableField("LglType")
    private String LglType;

    /**
     * $column.columnComment
     */
    @TableField("LglName")
    private String LglName;

    /**
     * $column.columnComment
     */
    @TableField("Contrl")
    private String Contrl;

    /**
     * $column.columnComment
     */
    @TableField("LglContent")
    private String LglContent;




}
