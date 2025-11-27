package org.dromara.system.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.dromara.common.mybatis.core.page.TableDataInfo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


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
