package org.dromara.system.service;

import org.dromara.system.domain.IeVendemployeepending;
import org.dromara.system.domain.vo.IeVendemployeependingVo;
import org.dromara.system.domain.bo.IeVendemployeependingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品准入合作方信息Service接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
public interface IIeVendemployeependingService {

    /**
     * 查询商品准入合作方信息
     *
     * @param vendorno 主键
     * @return 商品准入合作方信息
     */
    IeVendemployeependingVo queryById(String vendorno);

    /**
     * 分页查询商品准入合作方信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入合作方信息分页列表
     */
    TableDataInfo<IeVendemployeependingVo> queryPageList(IeVendemployeependingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品准入合作方信息列表
     *
     * @param bo 查询条件
     * @return 商品准入合作方信息列表
     */
    List<IeVendemployeependingVo> queryList(IeVendemployeependingBo bo);

    /**
     * 新增商品准入合作方信息
     *
     * @param bo 商品准入合作方信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendemployeependingBo bo);

    /**
     * 修改商品准入合作方信息
     *
     * @param bo 商品准入合作方信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendemployeependingBo bo);

    /**
     * 校验并批量删除商品准入合作方信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeVendemployeependingBo> IeVendemployeependingBos);

    void deleteByVendorno(String vendorno);

    void deleteByVendornoList(Collection<String> ids);

    List<IeVendemployeependingVo> queryListEx(IeVendemployeependingBo ieVendemployeependingBo);
}
