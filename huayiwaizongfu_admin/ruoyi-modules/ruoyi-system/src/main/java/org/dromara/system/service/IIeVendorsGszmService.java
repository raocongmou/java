package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsGszm;
import org.dromara.system.domain.vo.IeVendorsGszmVo;
import org.dromara.system.domain.bo.IeVendorsGszmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 启信宝主Service接口
 *
 * @author Xsx
 * @date 2025-03-03
 */
public interface IIeVendorsGszmService {

    /**
     * 查询启信宝主
     *
     * @param eid 主键
     * @return 启信宝主
     */
    IeVendorsGszmVo queryById(String eid);

    /**
     * 分页查询启信宝主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝主分页列表
     */
    TableDataInfo<IeVendorsGszmVo> queryPageList(IeVendorsGszmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的启信宝主列表
     *
     * @param bo 查询条件
     * @return 启信宝主列表
     */
    List<IeVendorsGszmVo> queryList(IeVendorsGszmBo bo);

    /**
     * 新增启信宝主
     *
     * @param bo 启信宝主
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsGszmBo bo);

    /**
     * 修改启信宝主
     *
     * @param bo 启信宝主
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsGszmBo bo);

    /**
     * 校验并批量删除启信宝主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsGszmBo> IeVendorsGszmBos);
}
