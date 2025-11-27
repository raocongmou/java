package org.dromara.system.modules.tax.refund.domain.bo;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 创建批次子对象
 */
@Data
@Schema
public class CreateDeclarationBatchDetailBo {

    /**
     * 发票号
     */
    @NotEmpty
    private String exportInvoiceNo;
    /**
     * 关联号
     */
    @NotNull
    private Integer index;


}
