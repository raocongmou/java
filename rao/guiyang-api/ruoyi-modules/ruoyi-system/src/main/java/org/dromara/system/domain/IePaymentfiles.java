package org.dromara.system.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 付款单附件对象 ie_paymentfiles
 *
 * @author Xsx
 * @date 2024-11-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ie_paymentfiles")
public class IePaymentfiles extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 主表id
     */
    private Long docentry;

    /**
     * ossid
     */
    private Long ossid;

    /**
     * 文件url
     */
    private String fileurl;

    /**
     * 附件标题
     */
    private String title;

    /**
     * 文件后缀名
     */
    private String fileSuffix;

}
