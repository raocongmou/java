package org.dromara.system.service;

import org.dromara.system.domain.IeCertOriginRegForms;
import org.dromara.system.domain.vo.IeCertOriginRegFormsVo;
import org.dromara.system.domain.bo.IeCertOriginRegFormsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.List;

/**
 * 产地登记Service接口
 *
 * @author Xsx
 * @date 2025-01-26
 */
public interface IIeCertOriginRegFormsService {

    /**
     * 查询产地登记
     *
     * @param pkid 主键
     * @return 产地登记
     */
    IeCertOriginRegFormsVo queryById(Long pkid);

    /**
     * 分页查询产地登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 产地登记分页列表
     */
    TableDataInfo<IeCertOriginRegFormsVo> queryPageList(IeCertOriginRegFormsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的产地登记列表
     *
     * @param bo 查询条件
     * @return 产地登记列表
     */
    List<IeCertOriginRegFormsVo> queryList(IeCertOriginRegFormsBo bo);

    /**
     * 新增产地登记
     *
     * @param bo 产地登记
     * @return 是否新增成功
     */
    Long insertByBo(IeCertOriginRegFormsBo bo) throws UnsupportedEncodingException;

    /**
     * 修改产地登记
     *
     * @param bo 产地登记
     * @return 是否修改成功
     */
    Long updateByBo(IeCertOriginRegFormsBo bo);

    /**
     * 校验并批量删除产地登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeCertOriginRegFormsBo> IeCertOriginRegFormsBos);
}
