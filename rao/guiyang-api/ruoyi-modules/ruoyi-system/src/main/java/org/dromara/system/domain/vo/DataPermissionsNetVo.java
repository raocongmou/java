package org.dromara.system.domain.vo;

import org.dromara.system.domain.DataPermissionsNet;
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
 * data_permissions和data_permissions_onlyuser的id关联视图对象 data_permissions_net
 *
 * @author Xsx
 * @date 2024-12-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DataPermissionsNet.class)
public class DataPermissionsNetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long pkid;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long permissionsuId;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long permissionsId;


}
