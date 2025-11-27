package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_warehouse_flow_trace")
public class HhywWarehouseFlowTrace extends MyBaseEntity{

    @TableId(value = "pkid", type = IdType.AUTO)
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
