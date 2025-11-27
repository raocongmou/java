package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 单据编号表对象 IE_StandardDoc
 *
 * @author Xsx
 * @date 2025-01-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_StandardDoc")
public class IeStandarddoc extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 单据编号
     */
    @TableId(value = "ObjectNo", type = IdType.INPUT)
    private String ObjectNo;

    /**
     * 英文名
     */
    @TableField("ObjNameE")
    private String ObjNameE;

    /**
     * 中文名
     */
    @TableField("ObjNameC")
    private String ObjNameC;

    /**
     * 题头
     */
    @TableField("TitleName")
    private String TitleName;

    @TableField("DataCtrl")
    private String DataCtrl;





    /**
     * $column.columnComment
     */
    @TableField("ObjFunction")
    private String ObjFunction;

    /**
     * $column.columnComment
     */
    @TableField("ObjType")
    private String ObjType;

    /**
     * $column.columnComment
     */
    @TableField("ObjGroup")
    private String ObjGroup;

    /**
     * $column.columnComment
     */
    @TableField("AuditCtrl")
    private String AuditCtrl;



    /**
     * $column.columnComment
     */
    @TableField("LegolCtrl")
    private String LegolCtrl;

    /**
     * $column.columnComment
     */
    @TableField("OrdCtrl")
    private String OrdCtrl;

    /**
     * $column.columnComment
     */
    @TableField("Contrl")
    private String Contrl;



    /**
     * $column.columnComment
     */
    @TableField("TitleCtrl")
    private String TitleCtrl;

    /**
     * $column.columnComment
     */
    @TableField("TableName")
    private String TableName;

    /**
     * $column.columnComment
     */
    @TableField("PKname")
    private String PKname;

    /**
     * $column.columnComment
     */
    @TableField("PKtype")
    private String PKtype;

    /**
     * $column.columnComment
     */
    @TableField("EmpFieldName")
    private String EmpFieldName;

    /**
     * $column.columnComment
     */
    @TableField("InputFieldName")
    private String InputFieldName;

    /**
     * $column.columnComment
     */
    @TableField("AuditSql")
    private String AuditSql;

    /**
     * $column.columnComment
     */
    @TableField("CommonC")
    private String CommonC;

    /**
     * $column.columnComment
     */
    @TableField("billname")
    private String billname;


}
