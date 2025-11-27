package org.dromara.system.service;

import org.dromara.system.domain.vo.IeCustomersVo;
import org.dromara.system.domain.bo.IeCustomersBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;

import java.util.Collection;
import java.util.List;

/**
 * 境外客户信息Service接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
public interface IIeCustomersService {

    /**
     * 查询境外客户信息
     *
     * @param custno 主键
     * @return 境外客户信息
     */
    IeCustomersVo queryById(String custno);

    /**
     * 分页查询境外客户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 境外客户信息分页列表
     */
    TableDataInfo<IeCustomersVo> queryPageList(IeCustomersBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的境外客户信息列表
     *
     * @param bo 查询条件
     * @return 境外客户信息列表
     */
    List<IeCustomersVo> queryList(IeCustomersBo bo);

    /**
     * 新增境外客户信息
     *
     * @param bo 境外客户信息
     * @return 是否新增成功
     */
    String insertByBo(IeCustomersBo bo);

    /**
     * 修改境外客户信息
     *
     * @param bo 境外客户信息
     * @return 是否修改成功
     */
    String updateByBo(IeCustomersBo bo);

    /**
     * 校验并批量删除境外客户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeCustomersBo> IeCustomersBos);

    IeInvcontactinfoVo getInfoByAbbreviation(IeCustomersBo bo);

    Boolean checkCompanyName(String companyName);
}
