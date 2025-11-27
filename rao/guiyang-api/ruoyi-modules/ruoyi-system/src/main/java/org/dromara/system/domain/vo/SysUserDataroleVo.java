package org.dromara.system.domain.vo;

import org.dromara.system.domain.SysUserDatarole;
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
 * 用户和数据角色关联视图对象 sys_user_datarole
 *
 * @author Xsx
 * @date 2024-12-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SysUserDatarole.class)
public class SysUserDataroleVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @ExcelProperty(value = "用户ID")
    private Long userId;

    /**
     * 角色ID
     */
    @ExcelProperty(value = "角色ID")
    private Long dataroleId;


}
