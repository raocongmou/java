package org.dromara.resource.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.resource.domain.FileDetail;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 文件记录视图对象 file_detail
 *
 * @author Xsx
 * @date 2025-07-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = FileDetail.class)
public class FileDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件id
     */
    @ExcelProperty(value = "文件id")
    @JsonProperty("id")
    private String id;

    /**
     * 文件访问地址
     */
    @ExcelProperty(value = "文件访问地址")
    @JsonProperty("url")
    private String url;

    /**
     * 文件大小，单位字节
     */
    @ExcelProperty(value = "文件大小，单位字节")
    @JsonProperty("size")
    private Long size;

    /**
     * 文件名称
     */
    @ExcelProperty(value = "文件名称")
    @JsonProperty("filename")
    private String filename;

    /**
     * 原始文件名
     */
    @ExcelProperty(value = "原始文件名")
    @JsonProperty("original_filename")
    private String originalFilename;

    /**
     * 基础存储路径
     */
    @ExcelProperty(value = "基础存储路径")
    @JsonProperty("base_path")
    private String basePath;

    /**
     * 存储路径
     */
    @ExcelProperty(value = "存储路径")
    @JsonProperty("path")
    private String path;

    /**
     * 文件扩展名
     */
    @ExcelProperty(value = "文件扩展名")
    @JsonProperty("ext")
    private String ext;

    /**
     * MIME类型
     */
    @ExcelProperty(value = "MIME类型")
    @JsonProperty("content_type")
    private String contentType;

    /**
     * 存储平台
     */
    @ExcelProperty(value = "存储平台")
    @JsonProperty("platform")
    private String platform;

    /**
     * 缩略图访问路径
     */
    @ExcelProperty(value = "缩略图访问路径")
    @JsonProperty("th_url")
    private String thUrl;

    /**
     * 缩略图名称
     */
    @ExcelProperty(value = "缩略图名称")
    @JsonProperty("th_filename")
    private String thFilename;

    /**
     * 缩略图大小，单位字节
     */
    @ExcelProperty(value = "缩略图大小，单位字节")
    @JsonProperty("th_size")
    private Long thSize;

    /**
     * 缩略图MIME类型
     */
    @ExcelProperty(value = "缩略图MIME类型")
    @JsonProperty("th_content_type")
    private String thContentType;

    /**
     * 文件所属对象id
     */
    @ExcelProperty(value = "文件所属对象id")
    @JsonProperty("object_id")
    private String objectId;

    /**
     * 文件所属对象类型，例如用户头像，评价图片
     */
    @ExcelProperty(value = "文件所属对象类型，例如用户头像，评价图片")
    @JsonProperty("object_type")
    private String objectType;

    /**
     * 文件元数据
     */
    @ExcelProperty(value = "文件元数据")
    @JsonProperty("metadata")
    private String metadata;

    /**
     * 文件用户元数据
     */
    @ExcelProperty(value = "文件用户元数据")
    @JsonProperty("user_metadata")
    private String userMetadata;

    /**
     * 缩略图元数据
     */
    @ExcelProperty(value = "缩略图元数据")
    @JsonProperty("th_metadata")
    private String thMetadata;

    /**
     * 缩略图用户元数据
     */
    @ExcelProperty(value = "缩略图用户元数据")
    @JsonProperty("th_user_metadata")
    private String thUserMetadata;

    /**
     * 附加属性
     */
    @ExcelProperty(value = "附加属性")
    @JsonProperty("attr")
    private String attr;

    /**
     * 文件ACL
     */
    @ExcelProperty(value = "文件ACL")
    @JsonProperty("file_acl")
    private String fileAcl;

    /**
     * 缩略图文件ACL
     */
    @ExcelProperty(value = "缩略图文件ACL")
    @JsonProperty("th_file_acl")
    private String thFileAcl;

    /**
     * 哈希信息
     */
    @ExcelProperty(value = "哈希信息")
    @JsonProperty("hash_info")
    private String hashInfo;

    /**
     * 上传ID，仅在手动分片上传时使用
     */
    @ExcelProperty(value = "上传ID，仅在手动分片上传时使用")
    @JsonProperty("upload_id")
    private String uploadId;

    /**
     * 上传状态，仅在手动分片上传时使用，1：初始化完成，2：上传完成
     */
    @ExcelProperty(value = "上传状态，仅在手动分片上传时使用，1：初始化完成，2：上传完成")
    @JsonProperty("upload_status")
    private Long uploadStatus;


}
