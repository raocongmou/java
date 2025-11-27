package org.dromara.system.modules.tax.refund.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.io.Serializable;


/**
 * 申报匹配修改请求对象
 */
@Data
@Schema
public class DeclarationMatchListBo extends PageQuery implements Serializable {

    /**
     * 出口发票号
     */
    private String exportInvoiceNo;

    /**
     * 报关单号
     */
    private String customsDeclaration;

    /**
     * 申报开始日期
     */
    private String sbStartDate;
    /**
     * 申报结束日期
     */
    private String sbEndDate;


    /**
     * 申报年月
     */
    private String sbym;


    /**
     * 申报批次号
     */
    private String sbpc;


    /**
     * 公司简称
     */
    private String conamejc;


    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    private String relno;


    /**
     * 进货凭证号
     */
    private String poinvno;

}
