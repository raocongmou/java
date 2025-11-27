package org.dromara.system.domain.vo.baobiao;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@ExcelIgnoreUnannotated
public class BaobiaoSignoutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 部门ID
     */
    private Integer id;
    /**
     * 部门ID(与id相同)
     */
    private Integer deptid;

    /**
     * 签到员工数
     */
    private Integer signcount;

    /**
     * 外出员工数
     */
    private Integer outcount;

    /**
     * 未外出员工数(签到员工数-外出员工数)
     */
    private Integer nooutcount;

    /**
     * 部门名称
     */
    private String deptname;


}
