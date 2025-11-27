package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 *
 * @TableName ie_consign_jzdetail
 */
@TableName(value ="ie_consign_jzdetail")
@DS("sqlserverdb")
@Data
public class IeConsignJzdetail implements Serializable {
    /**
     *
     */
    @TableId(value = "sid", type = IdType.AUTO)
    private Integer sid;

    /**
     *
     */
    @TableField(value = "employeeid")
    private Integer employeeid;

    /**
     *
     */
    @TableField(value = "totalyeamount")
    private BigDecimal totalyeamount;

    /**
     *
     */
    @TableField(value = "lryeamount")
    private BigDecimal lryeamount;

    /**
     *
     */
    @TableField(value = "payyeamount")
    private BigDecimal payyeamount;

    /**
     *
     */
    @TableField(value = "startdate")
    private Date startdate;

    /**
     *
     */
    @TableField(value = "enddate")
    private Date enddate;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
