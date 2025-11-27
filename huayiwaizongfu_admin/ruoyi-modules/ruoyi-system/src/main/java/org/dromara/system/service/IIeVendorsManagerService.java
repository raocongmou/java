package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsManager;
import org.dromara.system.domain.vo.IeVendorsManagerVo;
import org.dromara.system.domain.bo.IeVendorsManagerBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 启信宝主要人员Service接口
 *
 * @author Xsx
 * @date 2025-03-04
 */
public interface IIeVendorsManagerService {

    /**
     * 查询启信宝主要人员
     *
     * @param infoid 主键
     * @return 启信宝主要人员
     */
    IeVendorsManagerVo queryById(Long infoid);

    /**
     * 分页查询启信宝主要人员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝主要人员分页列表
     */
    TableDataInfo<IeVendorsManagerVo> queryPageList(IeVendorsManagerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的启信宝主要人员列表
     *
     * @param bo 查询条件
     * @return 启信宝主要人员列表
     */
    List<IeVendorsManagerVo> queryList(IeVendorsManagerBo bo);

    /**
     * 新增启信宝主要人员
     *
     * @param bo 启信宝主要人员
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsManagerBo bo);

    /**
     * 修改启信宝主要人员
     *
     * @param bo 启信宝主要人员
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsManagerBo bo);

    /**
     * 校验并批量删除启信宝主要人员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsManagerBo> IeVendorsManagerBos);
}
