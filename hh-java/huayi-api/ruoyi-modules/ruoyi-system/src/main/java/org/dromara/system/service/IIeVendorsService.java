package org.dromara.system.service;

import org.dromara.system.domain.IeVendors;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeVendorsVo;
import org.dromara.system.domain.bo.IeVendorsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内公司Service接口
 *
 * @author Xsx
 * @date 2025-01-26
 */
public interface IIeVendorsService {

    /**
     * 查询国内公司
     *
     * @param vendorno 主键
     * @return 国内公司
     */
    IeVendorsVo queryById(String vendorno);

    /**
     * 分页查询国内公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内公司分页列表
     */
    TableDataInfo<IeVendorsVo> queryPageListByPurchase(IeVendorsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内公司列表
     *
     * @param bo 查询条件
     * @return 国内公司列表
     */
    List<IeVendorsVo> queryList(IeVendorsBo bo);

    /**
     * 新增国内公司
     *
     * @param bo 国内公司
     * @return 是否新增成功
     */
    String insertByBo(IeVendorsBo bo);

    /**
     * 修改国内公司
     *
     * @param bo 国内公司
     * @return 是否修改成功
     */
    String updateByBo(IeVendorsBo bo);

    /**
     * 校验并批量删除国内公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsBo> IeVendorsBos);

    TableDataInfo<IeVendorsVo> queryPageListV(IeVendorsBo bo, PageQuery pageQuery);

    boolean checkvendors(IeVendorsBo bo);
}
