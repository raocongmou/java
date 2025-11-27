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
@DS("kingbase")
@TableName("IE_LegalDoc")
public class IeLegaldoc extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableField("LglDocId")
    private Long LglDocId;

    /**
     *
     */
    @TableField("LglCode")
    private String LglCode;

    /**
     *
     */
    @TableField("LglLang")
    private String LglLang;

    /**
     *
     */
    @TableField("LglType")
    private String LglType;

    /**
     *
     */
    @TableField("LglName")
    private String LglName;

    /**
     *
     */
    @TableField("Contrl")
    private String Contrl;

    /**
     *
     */
    @TableField("LglContent")
    private String LglContent;




}
