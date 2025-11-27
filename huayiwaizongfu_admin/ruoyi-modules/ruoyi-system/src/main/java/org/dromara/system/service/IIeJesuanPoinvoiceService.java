package org.dromara.system.service;

import org.dromara.system.domain.IeJesuanPoinvoice;
import org.dromara.system.domain.vo.IeJesuanPoinvoiceVo;
import org.dromara.system.domain.bo.IeJesuanPoinvoiceBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 结算单开票信息Service接口
 *
 * @author Xsx
 * @date 2025-01-24
 */
public interface IIeJesuanPoinvoiceService {

    /**
     * 查询结算单开票信息
     *
     * @param MID 主键
     * @return 结算单开票信息
     */
    IeJesuanPoinvoiceVo queryById(Long MID);

    /**
     * 分页查询结算单开票信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单开票信息分页列表
     */
    TableDataInfo<IeJesuanPoinvoiceVo> queryPageList(IeJesuanPoinvoiceBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的结算单开票信息列表
     *
     * @param bo 查询条件
     * @return 结算单开票信息列表
     */
    List<IeJesuanPoinvoiceVo> queryList(IeJesuanPoinvoiceBo bo);

    /**
     * 新增结算单开票信息
     *
     * @param bo 结算单开票信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeJesuanPoinvoiceBo bo);

    /**
     * 修改结算单开票信息
     *
     * @param bo 结算单开票信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeJesuanPoinvoiceBo bo);

    /**
     * 校验并批量删除结算单开票信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeJesuanPoinvoiceBo> IeJesuanPoinvoiceBos);

    void deleteWithValidBySId(Long sid);
}
