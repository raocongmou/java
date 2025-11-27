package org.dromara.system.service;

import org.dromara.system.domain.IeWindControls;
import org.dromara.system.domain.vo.IeWindControlsVo;
import org.dromara.system.domain.bo.IeWindControlsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 风控单Service接口
 *
 * @author skype
 * @date 2025-03-12
 */
public interface IIeWindControlsService {

    /**
     * 查询风控单
     *
     * @param docid 主键
     * @return 风控单
     */
    IeWindControlsVo queryById(Long docid);

    /**
     * 分页查询风控单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控单分页列表
     */
    TableDataInfo<IeWindControlsVo> queryPageList(IeWindControlsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风控单列表
     *
     * @param bo 查询条件
     * @return 风控单列表
     */
    List<IeWindControlsVo> queryList(IeWindControlsBo bo);

    /**
     * 新增风控单
     *
     * @param bo 风控单
     * @return 是否新增成功
     */
    Map<String,Object> insertByBo(IeWindControlsBo bo);

    /**
     * 修改风控单
     *
     * @param bo 风控单
     * @return 是否修改成功
     */
    Map<String,Object> updateByBo(IeWindControlsBo bo);

    /**
     * 校验并批量删除风控单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeWindControlsBo> IeWindControlsBos);


    int cancelAudit(String docno);


    int audit(IeWindControlsBo bo);

    Boolean  selectWindControlsByInvoiceNo(String invoiceNo);


    String selectWindControlsByVendorname(String vendorname);
}
