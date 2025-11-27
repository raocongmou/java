package org.dromara.system.service;

import org.dromara.system.domain.IeCrmCustomers;
import org.dromara.system.domain.vo.IeCrmCustomersVo;
import org.dromara.system.domain.bo.IeCrmCustomersBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 客户资料Service接口
 *
 * @author Xsx
 * @date 2025-02-22
 */
public interface IIeCrmCustomersService {

    /**
     * 查询客户资料
     *
     * @param pkid 主键
     * @return 客户资料
     */
    IeCrmCustomersVo queryById(Long pkid);

    /**
     * 分页查询客户资料列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户资料分页列表
     */
    TableDataInfo<IeCrmCustomersVo> queryPageList(IeCrmCustomersBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的客户资料列表
     *
     * @param bo 查询条件
     * @return 客户资料列表
     */
    List<IeCrmCustomersVo> queryList(IeCrmCustomersBo bo);

    /**
     * 新增客户资料
     *
     * @param bo 客户资料
     * @return 是否新增成功
     */
    Boolean insertByBo(IeCrmCustomersBo bo);

    /**
     * 修改客户资料
     *
     * @param bo 客户资料
     * @return 是否修改成功
     */
    Boolean updateByBo(IeCrmCustomersBo bo);

    /**
     * 校验并批量删除客户资料信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeCrmCustomersBo> IeCrmCustomersBos);
}
