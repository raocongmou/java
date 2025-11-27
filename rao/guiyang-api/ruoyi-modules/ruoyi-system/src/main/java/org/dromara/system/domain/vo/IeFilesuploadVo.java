package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeFilesupload;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 通用单据附件视图对象 ie_filesupload
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeFilesupload.class)
public class IeFilesuploadVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 对应表id
     */
    @ExcelProperty(value = "对应表id")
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

    /**
     * 上传的对应的表模块编号
     */
    @ExcelProperty(value = "上传的对应的表模块编号")
    private String objectno;


    private String objno;

    private String fileclass;

    @JsonProperty("nickName")
    private String nickName;

    @JsonProperty("createTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;



}
