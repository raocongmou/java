package org.dromara.system.service;

import org.dromara.system.domain.IePolicyRegForms;
import org.dromara.system.domain.vo.IePolicyRegFormsVo;
import org.dromara.system.domain.bo.IePolicyRegFormsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.List;

/**
 * 保单登记Service接口
 *
 * @author Xsx
 * @date 2025-01-26
 */
public interface IIePolicyRegFormsService {

    /**
     * 查询保单登记
     *
     * @param pkid 主键
     * @return 保单登记
     */
    IePolicyRegFormsVo queryById(Long pkid);

    /**
     * 分页查询保单登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保单登记分页列表
     */
    TableDataInfo<IePolicyRegFormsVo> queryPageList(IePolicyRegFormsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的保单登记列表
     *
     * @param bo 查询条件
     * @return 保单登记列表
     */
    List<IePolicyRegFormsVo> queryList(IePolicyRegFormsBo bo);

    /**
     * 新增保单登记
     *
     * @param bo 保单登记
     * @return 是否新增成功
     */
    Long insertByBo(IePolicyRegFormsBo bo) throws UnsupportedEncodingException;

    /**
     * 修改保单登记
     *
     * @param bo 保单登记
     * @return 是否修改成功
     */
    Long updateByBo(IePolicyRegFormsBo bo);

    /**
     * 校验并批量删除保单登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IePolicyRegFormsBo> IePolicyRegFormsBos);
}
