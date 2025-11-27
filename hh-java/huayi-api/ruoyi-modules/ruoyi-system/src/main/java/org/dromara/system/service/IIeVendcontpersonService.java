package org.dromara.system.service;

import org.dromara.system.domain.IeVendcontperson;
import org.dromara.system.domain.vo.IeVendcontpersonVo;
import org.dromara.system.domain.bo.IeVendcontpersonBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内公司联系人Service接口
 *
 * @author Xsx
 * @date 2025-03-07
 */
public interface IIeVendcontpersonService {

    /**
     * 查询国内公司联系人
     *
     * @param VendorConperId 主键
     * @return 国内公司联系人
     */
    IeVendcontpersonVo queryById(Long VendorConperId);

    /**
     * 分页查询国内公司联系人列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内公司联系人分页列表
     */
    TableDataInfo<IeVendcontpersonVo> queryPageList(IeVendcontpersonBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内公司联系人列表
     *
     * @param bo 查询条件
     * @return 国内公司联系人列表
     */
    List<IeVendcontpersonVo> queryList(IeVendcontpersonBo bo);

    /**
     * 新增国内公司联系人
     *
     * @param bo 国内公司联系人
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendcontpersonBo bo);

    /**
     * 修改国内公司联系人
     *
     * @param bo 国内公司联系人
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendcontpersonBo bo);

    /**
     * 校验并批量删除国内公司联系人信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendcontpersonBo> IeVendcontpersonBos);

    boolean updateBatch(List<IeVendcontpersonBo> IeVendcontpersonBos);

}
