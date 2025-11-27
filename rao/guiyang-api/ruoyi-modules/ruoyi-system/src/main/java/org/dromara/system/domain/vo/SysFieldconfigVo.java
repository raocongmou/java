package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.SysFieldconfig;

import java.io.Serial;
import java.io.Serializable;



/**
 * 自定义列字段配置视图对象 sys_fieldconfig
 *
 * @author Xsx
 * @date 2024-12-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysFieldconfig.class)
public class SysFieldconfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 缓存名称
     */
    @ExcelProperty(value = "缓存名称")
    private String storekey;

    /**
     * 字段配置
     */
    @ExcelProperty(value = "字段配置")
    private String storedata;


    private Long createBy;


}
