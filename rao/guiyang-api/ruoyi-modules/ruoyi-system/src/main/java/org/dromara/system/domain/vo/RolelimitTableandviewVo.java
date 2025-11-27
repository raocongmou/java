package org.dromara.system.domain.vo;

import org.dromara.system.domain.RolelimitTableandview;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 数据角色的列权限  信息视图对象 rolelimit_tableandview
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = RolelimitTableandview.class)
public class RolelimitTableandviewVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long roletableId;

    /**
     * 数据源名称
     */
    @ExcelProperty(value = "数据源名称")
    private String dataName;

    /**
     * 表名称
     */
    @ExcelProperty(value = "表名称")
    private String tableName;

    /**
     * 表描述
     */
    @ExcelProperty(value = "表描述")
    private String tableComment;

    /**
     * 角色主键
     */
    @ExcelProperty(value = "角色主键")
    private Long dataroleId;


    private String roleName;


}
