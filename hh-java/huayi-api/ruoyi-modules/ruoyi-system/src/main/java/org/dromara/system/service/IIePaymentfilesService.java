package org.dromara.system.service;

import org.dromara.system.domain.IePaymentfiles;
import org.dromara.system.domain.vo.IePaymentfilesVo;
import org.dromara.system.domain.bo.IePaymentfilesBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 付款单附件Service接口
 *
 * @author Xsx
 * @date 2024-11-30
 */
public interface IIePaymentfilesService {

    /**
     * 查询付款单附件
     *
     * @param id 主键
     * @return 付款单附件
     */
    IePaymentfilesVo queryById(Long id);

    /**
     * 分页查询付款单附件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 付款单附件分页列表
     */
    TableDataInfo<IePaymentfilesVo> queryPageList(IePaymentfilesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的付款单附件列表
     *
     * @param bo 查询条件
     * @return 付款单附件列表
     */
    List<IePaymentfilesVo> queryList(IePaymentfilesBo bo);

    /**
     * 新增付款单附件
     *
     * @param bo 付款单附件
     * @return 是否新增成功
     */
    Boolean insertByBo(IePaymentfilesBo bo);

    /**
     * 修改付款单附件
     *
     * @param bo 付款单附件
     * @return 是否修改成功
     */
    Boolean updateByBo(IePaymentfilesBo bo);

    /**
     * 校验并批量删除付款单附件信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
