package org.dromara.system.domain.vo;

import org.dromara.system.domain.DataPermissions;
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
 * 数据权限关联视图对象 data_permissions
 *
 * @author Xsx
 * @date 2024-12-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DataPermissions.class)
public class DataPermissionsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long permissionsId;

    /**
     * 用户ID
     */
    @ExcelProperty(value = "用户ID")
    private Long userId;

    /**
     * 数据对象名
     */
    @ExcelProperty(value = "数据对象名")
    private String dataobject;

    /**
     * 角色ID
     */
    @ExcelProperty(value = "角色ID")
    private Long dataroleId;

    /**
     * 类型 0 角色  1 用户
     */
    @ExcelProperty(value = "类型 0 角色  1 用户")
    private Long type;

    /**
     * 公司id
     */
    @ExcelProperty(value = "公司id")
    private Long companyId;

    /**
     * 项目id
     */
    @ExcelProperty(value = "项目id")
    private Long projectId;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    private Long deptId;


}
