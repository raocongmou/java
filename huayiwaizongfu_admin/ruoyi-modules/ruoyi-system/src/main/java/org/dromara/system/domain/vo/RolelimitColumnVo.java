package org.dromara.system.domain.vo;

import org.dromara.system.domain.RolelimitColumn;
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
 * 角色数据字段权限视图对象 rolelimit_column
 *
 * @author Xsx
 * @date 2024-12-16
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = RolelimitColumn.class)
public class RolelimitColumnVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @ExcelProperty(value = "编号")
    private Long rolecolumnId;

    /**
     * 主表主键
     */
    @ExcelProperty(value = "主表主键")
    private Long roletableId;

    /**
     * 列名称
     */
    @ExcelProperty(value = "列名称")
    private String columnName;

    /**
     * 列描述
     */
    @ExcelProperty(value = "列描述")
    private String columnComment;

    /**
     * 列类型
     */
    @ExcelProperty(value = "列类型")
    private String columnType;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sort;

    /**
     * 是否编辑字段（1是）
     */
    @ExcelProperty(value = "是否编辑字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "1=是")
    private String isEdit;

    /**
     * 是否查询字段（1是）
     */
    @ExcelProperty(value = "是否查询字段", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "1=是")
    private String isQuery;

}
