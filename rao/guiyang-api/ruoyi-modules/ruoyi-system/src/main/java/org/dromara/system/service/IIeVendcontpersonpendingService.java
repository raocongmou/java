package org.dromara.system.service;

import org.dromara.system.domain.vo.IeVendcontpersonpendingVo;
import org.dromara.system.domain.bo.IeVendcontpersonpendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品准入联系信息Service接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
public interface IIeVendcontpersonpendingService {

    /**
     * 查询商品准入联系信息
     *
     * @param VendorConperId 主键
     * @return 商品准入联系信息
     */
    IeVendcontpersonpendingVo queryById(Long VendorConperId);

    /**
     * 分页查询商品准入联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入联系信息分页列表
     */
    TableDataInfo<IeVendcontpersonpendingVo> queryPageList(IeVendcontpersonpendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品准入联系信息列表
     *
     * @param bo 查询条件
     * @return 商品准入联系信息列表
     */
    List<IeVendcontpersonpendingVo> queryList(IeVendcontpersonpendingBo bo);

    /**
     * 新增商品准入联系信息
     *
     * @param bo 商品准入联系信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendcontpersonpendingBo bo);

    /**
     * 修改商品准入联系信息
     *
     * @param bo 商品准入联系信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendcontpersonpendingBo bo);

    /**
     * 校验并批量删除商品准入联系信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendcontpersonpendingBo> IeVendcontpersonpendingBos);

    boolean updateBatch(List<IeVendcontpersonpendingBo> updateContpersonList);

    void deleteByVendornoList(Collection<String> ids);
}
