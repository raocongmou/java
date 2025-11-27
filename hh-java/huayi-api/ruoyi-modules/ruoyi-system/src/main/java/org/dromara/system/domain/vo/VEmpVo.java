package org.dromara.system.domain.vo;

import lombok.Data;

@Data
public class VEmpVo {

    private Integer employeeid;

    private String deptname;

    private String employeeno;

    private String employeename;

    /**
     * 单证员
     */
    private String docName;

    /**
     * 结算员
     */
    private String payName;
}
