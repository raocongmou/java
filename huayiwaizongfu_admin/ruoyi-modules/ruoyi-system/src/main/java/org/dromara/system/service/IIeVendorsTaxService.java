package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsTax;
import org.dromara.system.domain.vo.IeVendorsTaxVo;
import org.dromara.system.domain.bo.IeVendorsTaxBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 启信宝税务信息Service接口
 *
 * @author Xsx
 * @date 2025-03-04
 */
public interface IIeVendorsTaxService {

    /**
     * 查询启信宝税务信息
     *
     * @param infoid 主键
     * @return 启信宝税务信息
     */
    IeVendorsTaxVo queryById(Long infoid);

    /**
     * 分页查询启信宝税务信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝税务信息分页列表
     */
    TableDataInfo<IeVendorsTaxVo> queryPageList(IeVendorsTaxBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的启信宝税务信息列表
     *
     * @param bo 查询条件
     * @return 启信宝税务信息列表
     */
    List<IeVendorsTaxVo> queryList(IeVendorsTaxBo bo);

    /**
     * 新增启信宝税务信息
     *
     * @param bo 启信宝税务信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsTaxBo bo);

    /**
     * 修改启信宝税务信息
     *
     * @param bo 启信宝税务信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsTaxBo bo);

    /**
     * 校验并批量删除启信宝税务信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsTaxBo> IeVendorsTaxBos);
}
