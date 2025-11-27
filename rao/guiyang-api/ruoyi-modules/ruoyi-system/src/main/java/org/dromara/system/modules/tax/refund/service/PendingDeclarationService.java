package org.dromara.system.modules.tax.refund.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.modules.tax.refund.domain.bo.CreateDeclarationBatchBo;
import org.dromara.system.modules.tax.refund.domain.bo.DeclarationMatchListBo;
import org.dromara.system.modules.tax.refund.domain.bo.PendingDeclarationBo;
import org.dromara.system.modules.tax.refund.domain.vo.*;

import java.util.HashMap;
import java.util.List;

public interface PendingDeclarationService {

    TableDataInfo<PendingDeclarationVo> selectPendingDeclarationListByPage(PendingDeclarationBo vo);

    void updateInvoicingAndTaxRefund(PendingDeclarationVo vo);


    TempDeclarationListVo createDeclarationBatch(CreateDeclarationBatchBo batchNo);

    TableDataInfo<ExportImportInvoiceVo> selectExportImportInvoiceVo(String exportInvoiceNo, PageQuery query);


    TempDeclarationListVo addToCurrentBatch(CreateDeclarationBatchBo bo);


    TableDataInfo<QueryLabel> queryInvoiceNoList(String keyword, PageQuery query);

    TableDataInfo<QueryLabel> queryCustomsDeclarationList(String keyword, PageQuery query);

    List<QueryLabel> queryCompanyShortNameList(String keyword);

    HashMap<String, String> getLatestBatchNo(String yearMonth);


    TempDeclarationListVo saveCurrentBatch(TempDeclarationListVo bo);

    void officialDeclarationBatch(List<Integer> ids);

    void revocationDeclarationBatch(List<Integer> ids);


    void checkExportInvoiceNo(String exportInvoiceNo);


    TempDeclarationTblVo queryDeclarationMatchList(DeclarationMatchListBo bo);

    void removeDeclarationMatchList(DeclarationMatchListBo vo);
}
