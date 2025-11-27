package org.dromara.system.service;

import org.dromara.system.domain.IeProducttaxrate;
import org.dromara.system.domain.vo.IeProducttaxrateVo;
import org.dromara.system.domain.bo.IeProducttaxrateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品库税率表Service接口
 *
 * @author Xsx
 * @date 2025-08-13
 */
public interface IIeProducttaxrateService {

    /**
     * 查询商品库税率表
     *
     * @param pdtrid 主键
     * @return 商品库税率表
     */
    IeProducttaxrateVo queryById(Long pdtrid);

    /**
     * 分页查询商品库税率表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品库税率表分页列表
     */
    TableDataInfo<IeProducttaxrateVo> queryPageList(IeProducttaxrateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品库税率表列表
     *
     * @param bo 查询条件
     * @return 商品库税率表列表
     */
    List<IeProducttaxrateVo> queryList(IeProducttaxrateBo bo);

    /**
     * 新增商品库税率表
     *
     * @param bo 商品库税率表
     * @return 是否新增成功
     */
    Boolean insertByBo(IeProducttaxrateBo bo);

    /**
     * 修改商品库税率表
     *
     * @param bo 商品库税率表
     * @return 是否修改成功
     */
    Boolean updateByBo(IeProducttaxrateBo bo);

    /**
     * 校验并批量删除商品库税率表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeProducttaxrateBo> IeProducttaxrateBos);
}
