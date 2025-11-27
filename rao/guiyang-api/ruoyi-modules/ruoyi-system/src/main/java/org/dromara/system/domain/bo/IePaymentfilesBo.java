package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.IePaymentfiles;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 付款单附件业务对象 ie_paymentfiles
 *
 * @author Xsx
 * @date 2024-11-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IePaymentfiles.class, reverseConvertGenerate = false)
public class IePaymentfilesBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 主表id
     */
    @NotNull(message = "主表id不能为空", groups = { AddGroup.class, EditGroup.class })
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
    @NotBlank(message = "文件后缀名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileSuffix;
}
