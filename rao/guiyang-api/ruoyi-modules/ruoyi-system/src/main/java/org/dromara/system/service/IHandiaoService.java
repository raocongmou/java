package org.dromara.system.service;

import org.dromara.system.domain.Handiao;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.HandiaoVo;
import org.dromara.system.domain.bo.HandiaoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.Collection;
import java.util.List;

/**
 * 函调及代理证管理Service接口
 *
 * @author Xsx
 * @date 2025-08-08
 */
public interface IHandiaoService {

    /**
     * 查询函调及代理证管理
     *
     * @param hdid 主键
     * @return 函调及代理证管理
     */
    HandiaoVo queryById(Long hdid);

    /**
     * 分页查询函调及代理证管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 函调及代理证管理分页列表
     */
    TableDataInfo<HandiaoVo> queryPageList(HandiaoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的函调及代理证管理列表
     *
     * @param bo 查询条件
     * @return 函调及代理证管理列表
     */
    List<HandiaoVo> queryList(HandiaoBo bo);

    /**
     * 新增函调及代理证管理
     *
     * @param bo 函调及代理证管理
     * @return 是否新增成功
     */
    Boolean insertByBo(HandiaoBo bo);

    /**
     * 修改函调及代理证管理
     *
     * @param bo 函调及代理证管理
     * @return 是否修改成功
     */
    Boolean updateByBo(HandiaoBo bo);

    /**
     * 校验并批量删除函调及代理证管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HandiaoBo> HandiaoBos);

    TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery);
}
