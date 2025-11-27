package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeFilesupload;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 通用单据附件业务对象 ie_filesupload
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IeFilesupload.class, reverseConvertGenerate = false)
public class IeFilesuploadBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 对应表id
     */
    @NotNull(message = "对应表id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long docentry;

    /**
     * ossid
     */
    @NotNull(message = "ossid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ossid;

    /**
     * 文件url
     */
    @NotBlank(message = "文件url不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileurl;

    /**
     * 附件标题
     */
    @NotBlank(message = "附件标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 文件后缀名
     */

    private String fileSuffix;

    /**
     * 上传的对应的表模块编号
     */
    @NotBlank(message = "上传的对应的表模块编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    private String objno;

    /**
     * 分类
     */
    private String fileclass;


}
