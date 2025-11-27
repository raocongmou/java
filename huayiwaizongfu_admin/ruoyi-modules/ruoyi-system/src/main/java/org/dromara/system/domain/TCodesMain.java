package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

/**
 * 海关基础数据主对象 t_codes_main
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@DS("sqlserverdb")
@TableName("t_codes_main")
public class TCodesMain {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 编码分类
     */
    @TableField("codeobj")
    private String codeobj;

    /**
     * 中文备注
     */
    @TableField("codeobjdesc")
    private String codeobjdesc;

    /**
     * 主键
     */
    @TableId(value = "tcodetype_id", type = IdType.AUTO)
    private Long tcodetypeId;




}
