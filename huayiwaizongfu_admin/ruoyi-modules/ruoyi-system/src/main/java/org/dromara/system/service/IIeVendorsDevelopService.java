package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsDevelop;
import org.dromara.system.domain.vo.IeVendorsDevelopVo;
import org.dromara.system.domain.bo.IeVendorsDevelopBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 启信宝对外投资Service接口
 *
 * @author Xsx
 * @date 2025-03-03
 */
public interface IIeVendorsDevelopService {

    /**
     * 查询启信宝对外投资
     *
     * @param infoid 主键
     * @return 启信宝对外投资
     */
    IeVendorsDevelopVo queryById(Long infoid);

    /**
     * 分页查询启信宝对外投资列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝对外投资分页列表
     */
    TableDataInfo<IeVendorsDevelopVo> queryPageList(IeVendorsDevelopBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的启信宝对外投资列表
     *
     * @param bo 查询条件
     * @return 启信宝对外投资列表
     */
    List<IeVendorsDevelopVo> queryList(IeVendorsDevelopBo bo);

    /**
     * 新增启信宝对外投资
     *
     * @param bo 启信宝对外投资
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsDevelopBo bo);

    /**
     * 修改启信宝对外投资
     *
     * @param bo 启信宝对外投资
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsDevelopBo bo);

    /**
     * 校验并批量删除启信宝对外投资信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsDevelopBo> IeVendorsDevelopBos);
}
