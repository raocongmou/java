package org.dromara.system.service;

import cn.hutool.core.lang.Dict;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.VInvoicesJd;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.VInvoicesJdBo;
import org.dromara.system.domain.excelvo.IeInvoicesExcelVo;
import org.dromara.system.domain.vo.IeProtocollocVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.List;
import java.util.Map;

/**
* @author XSX
* @description 针对表【v_ie_invoices】的数据库操作Service
* @createDate 2025-01-06 21:58:43
*/
public interface VIeInvoicesService extends IService<VIeInvoices> {

    TableDataInfo<VIeInvoicesVo> queryPageList(IeInvoicesBo bo, PageQuery pageQuery);


    TableDataInfo<VIeInvoicesVo> queryPageListBytype(IeInvoicesBo bo, PageQuery pageQuery, String type);

    TableDataInfo<VIeInvoicesVo> getvInvoiceList(Integer userid, IeInvoicesBo bo, PageQuery pageQuery);


    TableDataInfo<VInvoicesJd> getvInvoiceListLy(VInvoicesJdBo bo, PageQuery pageQuery);

    IeProtocollocVo getProtocolLocinfo(Integer employeeid);

    TableDataInfo<VInvoicesJd> getvInvoiceListCw(VInvoicesJdBo bo, PageQuery pageQuery);

    void updateCmmsnsign1(String InvoiceNo);

    String getCmmsnsign1(String InvoiceNo);

    Map<String, Object> getFpinfo(String invoiceNo);

    List<IeInvoicesExcelVo> getExportList(Integer userid, IeInvoicesBo bo);

    boolean checkUser(Map<String, String> map);

    TableDataInfo<Dict> queryHezcxList(IaEmployeexBo bo, PageQuery pageQuery);
}
