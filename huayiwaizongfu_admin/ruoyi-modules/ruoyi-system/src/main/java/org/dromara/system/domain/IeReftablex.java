package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 业务基础数据主对象 IE_RefTableX
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@DS("sqlserverdb")
@TableName("IE_RefTableX")
public class IeReftablex{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "RefID", type = IdType.AUTO)
    private Long RefID;

    /**
     * 业务类型
     */
    @TableField("RefObj")
    private String RefObj;

    /**
     * 业务类型名称
     */
    @TableField("RefValue")
    private String RefValue;

    /**
     * 业务类型英文名
     */
    @TableField("RefValue_e")
    private String refvalueE;

    /**
     * 业务类型备注
     */
    @TableField("Class")
    private String Classs;




}
