package org.dromara.resource.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.resource.domain.FileDetail;

import java.io.Serial;

/**
 * 文件记录业务对象 file_detail
 *
 * @author Xsx
 * @date 2025-07-07
 */
@Data
@AutoMapper(target = FileDetail.class, reverseConvertGenerate = false)
public class FileDetailBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件id
     */
    @NotBlank(message = "文件id不能为空", groups = { EditGroup.class })
    private String id;

    /**
     * 文件访问地址
     */
    @NotBlank(message = "文件访问地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String url;

    /**
     * 文件大小，单位字节
     */
    @NotNull(message = "文件大小，单位字节不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long size;

    /**
     * 文件名称
     */
    @NotBlank(message = "文件名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String filename;

    /**
     * 原始文件名
     */
    @NotBlank(message = "原始文件名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String originalFilename;

    /**
     * 基础存储路径
     */
    @NotBlank(message = "基础存储路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private String basePath;

    /**
     * 存储路径
     */
    @NotBlank(message = "存储路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private String path;

    /**
     * 文件扩展名
     */
    @NotBlank(message = "文件扩展名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ext;

    /**
     * MIME类型
     */
    @NotBlank(message = "MIME类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contentType;

    /**
     * 存储平台
     */
    @NotBlank(message = "存储平台不能为空", groups = { AddGroup.class, EditGroup.class })
    private String platform;

    /**
     * 缩略图访问路径
     */
    @NotBlank(message = "缩略图访问路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thUrl;

    /**
     * 缩略图名称
     */
    @NotBlank(message = "缩略图名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thFilename;

    /**
     * 缩略图大小，单位字节
     */
    @NotNull(message = "缩略图大小，单位字节不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thSize;

    /**
     * 缩略图MIME类型
     */
    @NotBlank(message = "缩略图MIME类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thContentType;

    /**
     * 文件所属对象id
     */
    @NotBlank(message = "文件所属对象id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectId;

    /**
     * 文件所属对象类型，例如用户头像，评价图片
     */
    @NotBlank(message = "文件所属对象类型，例如用户头像，评价图片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectType;

    /**
     * 文件元数据
     */
    @NotBlank(message = "文件元数据不能为空", groups = { AddGroup.class, EditGroup.class })
    private String metadata;

    /**
     * 文件用户元数据
     */
    @NotBlank(message = "文件用户元数据不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userMetadata;

    /**
     * 缩略图元数据
     */
    @NotBlank(message = "缩略图元数据不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thMetadata;

    /**
     * 缩略图用户元数据
     */
    @NotBlank(message = "缩略图用户元数据不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thUserMetadata;

    /**
     * 附加属性
     */
    @NotBlank(message = "附加属性不能为空", groups = { AddGroup.class, EditGroup.class })
    private String attr;

    /**
     * 文件ACL
     */
    @NotBlank(message = "文件ACL不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileAcl;

    /**
     * 缩略图文件ACL
     */
    @NotBlank(message = "缩略图文件ACL不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thFileAcl;

    /**
     * 哈希信息
     */
    @NotBlank(message = "哈希信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hashInfo;

    /**
     * 上传ID，仅在手动分片上传时使用
     */
    @NotBlank(message = "上传ID，仅在手动分片上传时使用不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uploadId;

    /**
     * 上传状态，仅在手动分片上传时使用，1：初始化完成，2：上传完成
     */
    @NotNull(message = "上传状态，仅在手动分片上传时使用，1：初始化完成，2：上传完成不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long uploadStatus;



}
