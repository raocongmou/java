package org.dromara.system.service;

import org.dromara.system.domain.IeExpressRegForms;
import org.dromara.system.domain.vo.IeExpressRegFormsVo;
import org.dromara.system.domain.bo.IeExpressRegFormsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.List;

/**
 * 国际快递登记Service接口
 *
 * @author Xsx
 * @date 2025-02-03
 */
public interface IIeExpressRegFormsService {

    /**
     * 查询国际快递登记
     *
     * @param pkid 主键
     * @return 国际快递登记
     */
    IeExpressRegFormsVo queryById(Long pkid);

    /**
     * 分页查询国际快递登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国际快递登记分页列表
     */
    TableDataInfo<IeExpressRegFormsVo> queryPageList(IeExpressRegFormsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国际快递登记列表
     *
     * @param bo 查询条件
     * @return 国际快递登记列表
     */
    List<IeExpressRegFormsVo> queryList(IeExpressRegFormsBo bo);

    /**
     * 新增国际快递登记
     *
     * @param bo 国际快递登记
     * @return 是否新增成功
     */
    Long insertByBo(IeExpressRegFormsBo bo) throws UnsupportedEncodingException;

    /**
     * 修改国际快递登记
     *
     * @param bo 国际快递登记
     * @return 是否修改成功
     */
    Long updateByBo(IeExpressRegFormsBo bo);

    /**
     * 校验并批量删除国际快递登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeExpressRegFormsBo> IeExpressRegFormsBos);
}
