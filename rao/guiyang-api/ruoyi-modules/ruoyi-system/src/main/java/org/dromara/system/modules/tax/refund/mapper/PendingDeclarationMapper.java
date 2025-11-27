package org.dromara.system.modules.tax.refund.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.modules.tax.refund.domain.bo.PendingDeclarationBo;
import org.dromara.system.modules.tax.refund.domain.dto.GenerateTsSbDbFuncDto;
import org.dromara.system.modules.tax.refund.domain.vo.ExportImportInvoiceVo;
import org.dromara.system.modules.tax.refund.domain.vo.ExportInvoiceCheckVo;
import org.dromara.system.modules.tax.refund.domain.vo.PendingDeclarationVo;
import org.dromara.system.modules.tax.refund.domain.vo.QueryLabel;

import java.util.List;

@DS("kingbase")
@Mapper
public interface PendingDeclarationMapper {

    Page<PendingDeclarationVo> selectPendingDeclarationListByPage(@Param("page") Page<PendingDeclarationVo> page, @Param("bo") PendingDeclarationBo bo);

    void updateInvoicingAndTaxRefund(PendingDeclarationVo vo);

    List<ExportImportInvoiceVo> selectExportImportInvoiceVo(@Param("page") IPage<ExportImportInvoiceVo> build, @Param("exportInvoiceNo") String exportInvoiceNo);

    Page<QueryLabel> queryInvoiceNoList(@Param("page") Page page, @Param("keyword") String keyword);

    Page<QueryLabel> queryCustomsDeclarationList(@Param("page") Page page, @Param("keyword") String keyword);

    List<QueryLabel> queryCompanyShortNameList(@Param("keyword") String keyword);

    Integer getLatestBatchNo(String yearMonth);

    List<GenerateTsSbDbFuncDto> createDeclarationBatch(@Param("yearMonth") String yearMonth, @Param("batchNo") String batchNo, @Param("index") Integer index, @Param("exportInvoiceNo") String exportInvoiceNo);

    ExportInvoiceCheckVo checkExportInvoiceNo(@Param("exportInvoiceNo") String exportInvoiceNo);
}
