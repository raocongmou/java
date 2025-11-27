package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.HhywRecpayregists;
import org.dromara.system.domain.HhywWarehouseFlowTrace;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

@Data
@AutoMapper(target = HhywWarehouseFlowTrace.class, reverseConvertGenerate = false)
public class HhywWarehouseFlowTraceBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long pkid;

    @NotNull(message = "原始入库主表ID不能为空")
    private Integer warehsidi;

    @NotNull(message = "原始入库明细ID不能为空")
    private Integer warehsmidi;

    @NotNull(message = "出库主表ID不能为空")
    private Integer warehsido;

    @NotNull(message = "出库明细ID不能为空")
    private Integer warehsmido;

    @NotNull(message = "出入库单号不能为空")
    private Integer wareHsNo;

    private String wareHsClss;

    private Date recieveDate;

    private BigDecimal recQnttyPiece;

    private BigDecimal outFQnttyPiece1;

    private BigDecimal jysl;

    private String remark;

    private Integer empid;

}
