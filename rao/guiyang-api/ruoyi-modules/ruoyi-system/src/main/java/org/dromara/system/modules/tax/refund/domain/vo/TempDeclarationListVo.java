package org.dromara.system.modules.tax.refund.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.dromara.system.modules.tax.refund.domain.vo.TsCkhwVo;
import org.dromara.system.modules.tax.refund.domain.vo.TsJxhwVo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


/**
 * 创建批次返回数据
 */
@Data
@Schema
@ApiResponse
public class TempDeclarationListVo implements Serializable {


    /**
     * 年月
     */
    @NotEmpty
    private String yearMonth;

    /**
     * 批次
     */
    @NotEmpty
    private String batchNo;

    /**
     * 出口货物明细
     */
    @NotEmpty
    private List<TsCkhwVo> tsCkhwVos;

    /**
     * 进口货物明细
     */
    @NotEmpty
    private List<TsJxhwVo> tsJxhwVos;


    public TempDeclarationListVo() {
        tsCkhwVos = new ArrayList<>();
        tsJxhwVos = new ArrayList<>();
    }
}
