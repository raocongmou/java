package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsException;
import org.dromara.system.domain.vo.IeVendorsExceptionVo;
import org.dromara.system.domain.bo.IeVendorsExceptionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 启信宝融资情况Service接口
 *
 * @author Xsx
 * @date 2025-03-03
 */
public interface IIeVendorsExceptionService {

    /**
     * 查询启信宝融资情况
     *
     * @param infoid 主键
     * @return 启信宝融资情况
     */
    IeVendorsExceptionVo queryById(Long infoid);

    /**
     * 分页查询启信宝融资情况列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 启信宝融资情况分页列表
     */
    TableDataInfo<IeVendorsExceptionVo> queryPageList(IeVendorsExceptionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的启信宝融资情况列表
     *
     * @param bo 查询条件
     * @return 启信宝融资情况列表
     */
    List<IeVendorsExceptionVo> queryList(IeVendorsExceptionBo bo);

    /**
     * 新增启信宝融资情况
     *
     * @param bo 启信宝融资情况
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsExceptionBo bo);

    /**
     * 修改启信宝融资情况
     *
     * @param bo 启信宝融资情况
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsExceptionBo bo);

    /**
     * 校验并批量删除启信宝融资情况信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsExceptionBo> IeVendorsExceptionBos);
}
