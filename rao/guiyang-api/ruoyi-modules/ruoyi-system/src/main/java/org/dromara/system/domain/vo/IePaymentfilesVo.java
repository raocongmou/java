package org.dromara.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.IePaymentfiles;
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
 * 付款单附件视图对象 ie_paymentfiles
 *
 * @author Xsx
 * @date 2024-11-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePaymentfiles.class)
public class IePaymentfilesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 主表id
     */
    @ExcelProperty(value = "主表id")
    private Long docentry;

    /**
     * ossid
     */
    @ExcelProperty(value = "ossid")
    private Long ossid;

    /**
     * 文件url
     */
    @ExcelProperty(value = "文件url")
    private String fileurl;

    /**
     * 附件标题
     */
    @ExcelProperty(value = "附件标题")
    private String title;

    /**
     * 文件后缀名
     */
    @ExcelProperty(value = "文件后缀名")
    private String fileSuffix;

}
