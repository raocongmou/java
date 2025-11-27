package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.DecMatchM;
import org.dromara.system.domain.bo.DecSaveMatchBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.DecHeadVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.List;

/**
 * 匹配分析商品表Service接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
public interface IDecMatchMService {
    List<DecMatchM> listMatchm(String entryId);

    void saveProcess(DecSaveMatchBo bo);

    TableDataInfo<VIeInvoicesVo> getInvoList(String invoiceNo, PageQuery pageQuery);

}
