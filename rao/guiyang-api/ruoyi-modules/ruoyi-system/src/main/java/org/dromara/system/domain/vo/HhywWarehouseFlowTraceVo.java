package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.HhywRecpayregistm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywRecpayregistm.class)
public class HhywWarehouseFlowTraceVo implements Serializable {
    private Long pkid;

    private Integer warehsidi;

    private Integer warehsmidi;

    private Integer warehsido;

    private Integer warehsmido;

    private Integer wareHsNo;

    private String wareHsClss;

    private Date recieveDate;

    private BigDecimal recQnttyPiece;

    private BigDecimal outFQnttyPiece1;

    private BigDecimal jysl;

    private String remark;

    private Integer empid;



}
