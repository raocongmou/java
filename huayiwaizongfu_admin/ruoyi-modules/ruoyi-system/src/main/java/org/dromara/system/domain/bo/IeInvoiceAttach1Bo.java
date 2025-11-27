package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeInvoiceAttach1;

import java.io.Serial;
import java.util.Date;

/**
 * 单证单据打印业务对象 ie_invoice_attach1
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@AutoMapper(target = IeInvoiceAttach1.class, reverseConvertGenerate = false)
@EqualsAndHashCode(callSuper = true)
public class IeInvoiceAttach1Bo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    private Long attchid;

    /**
     * 出口单证号
     */
    private String invoiceno;

    /**
     * 单据类型
     */
    private String objectno;

    /**
     * 份数
     */
    private String refdocno;

    /**
     * 制单日期
     */
    private Date docdate;

    /**
     * 附加内容
     */
    private String ObjText;

    /**
     * 题头
     */
    private String TitleName;

    private Integer uniqueid;

    private String ObjNameC;

}
