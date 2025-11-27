package org.dromara.system.domain.bo;

import org.dromara.system.domain.DecMatchS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 报关单匹配业务对象 dec_match_s
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DecMatchS.class, reverseConvertGenerate = false)
public class DecMatchSBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String seqNo;

    /**
     * 报关单号
     */
    @NotBlank(message = "报关单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String entryId;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invno;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String item;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemname;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemtype;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemobj;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemvalue1;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemvalue2;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String itemvalue3;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long matchflag;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sortorder;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String process;

    /**
     *
     */
    @NotBlank(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private String processid;

    /**
     *
     */
    @NotNull(message = " 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date processdate;



}
