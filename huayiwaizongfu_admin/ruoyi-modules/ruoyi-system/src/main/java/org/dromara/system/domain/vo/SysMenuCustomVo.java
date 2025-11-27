package org.dromara.system.domain.vo;

import org.dromara.system.domain.SysMenuCustom;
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
 * 常用菜单视图对象 sys_menu_custom
 *
 * @author LionLi
 * @date 2024-12-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysMenuCustom.class)
public class SysMenuCustomVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long mcid;

    /**
     * 对应菜单管理的主键
     */
    @ExcelProperty(value = "对应菜单管理的主键")
    private Long menuId;

    /**
     * 菜单名称
     */
    private String menuName;



}
