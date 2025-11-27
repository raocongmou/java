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
@DS("kingbase")
@TableName("IE_StandardDoc")
public class IeStandarddoc extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 单据编号
     */
    @TableField("ObjectNo")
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




}
