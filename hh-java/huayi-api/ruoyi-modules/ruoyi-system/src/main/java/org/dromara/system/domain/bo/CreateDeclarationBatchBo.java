package org.dromara.system.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.io.Serializable;
import java.util.List;


/**
 * 创建批次请求对象
 */
@Data
@Schema
public class CreateDeclarationBatchBo implements Serializable {

    /**
     * 申报年月
     */
    @NotNull
    private String yearMonth;
    /**
     * 申报批次
     */
    @NotNull
    private String batchNo;


    /**
     * 发票号和关联号对象
     */
    @NotEmpty
    @Valid
    private List<CreateDeclarationBatchDetailBo> details;

}
