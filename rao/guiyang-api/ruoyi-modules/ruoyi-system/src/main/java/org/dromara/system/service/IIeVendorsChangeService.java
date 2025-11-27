package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsChange;
import org.dromara.system.domain.vo.IeVendorsChangeVo;
import org.dromara.system.domain.bo.IeVendorsChangeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 更名信息Service接口
 *
 * @author Xsx
 * @date 2025-03-07
 */
public interface IIeVendorsChangeService {

    /**
     * 查询更名信息
     *
     * @param pkid 主键
     * @return 更名信息
     */
    IeVendorsChangeVo queryById(Long pkid);

    /**
     * 分页查询更名信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 更名信息分页列表
     */
    TableDataInfo<IeVendorsChangeVo> queryPageList(IeVendorsChangeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的更名信息列表
     *
     * @param bo 查询条件
     * @return 更名信息列表
     */
    List<IeVendorsChangeVo> queryList(IeVendorsChangeBo bo);

    /**
     * 新增更名信息
     *
     * @param bo 更名信息
     * @return 是否新增成功
     */
    String insertByBo(IeVendorsChangeBo bo);

    /**
     * 修改更名信息
     *
     * @param bo 更名信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsChangeBo bo);

    /**
     * 校验并批量删除更名信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsChangeBo> IeVendorsChangeBos);
}
