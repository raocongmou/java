package org.dromara.system.modules.tax.refund.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.modules.tax.refund.domain.vo.TsCkhwVo;
import org.dromara.system.modules.tax.refund.domain.vo.TsJxhwVo;

import java.io.Serializable;


/**
 * 申报匹配返回数据
 */
@Data
@Schema
@ApiResponse
public class TempDeclarationTblVo implements Serializable {


    /**
     * 唯一批次号标识
     */
    private Boolean uniqueBatchNo;

    /**
     * 出口货物明细
     */
    @NotEmpty
    private TableDataInfo<TsCkhwVo> tsCkhwVos;

    /**
     * 进口货物明细
     */
    @NotEmpty
    private TableDataInfo<TsJxhwVo> tsJxhwVos;



}
