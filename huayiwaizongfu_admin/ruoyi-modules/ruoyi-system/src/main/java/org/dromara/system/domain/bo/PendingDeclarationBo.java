package org.dromara.system.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.io.Serializable;


/**
 * 开票 和 退税 修改请求对象
 */
@Data
@Schema
public class PendingDeclarationBo extends PageQuery implements Serializable {


    /**
     * 出口开始日期
     */
    private String exportStartDate;
    /**
     * 出口结束日期
     */
    private String exportEndDate;


    /**
     * 出口发票号
     */
    private String exportInvoiceNo;


    /**
     * 部门
     */
    private Integer deptId;

    /**
     * 业务员
     */
    private Integer employeeId;

    /**
     * 报关单号
     */
    private String customsDeclaration;

    /**
     * 公司简称
     */
    private String companyShortName;


    /**
     * 进项核销标志 (0 未核销 1 部分核销 2 全部核销)
     */
    private Integer inputVerifiFlag;


    /**
     * 需要过滤的出口发票号
     */
    private String[] filterExportInvoiceNo;

}
