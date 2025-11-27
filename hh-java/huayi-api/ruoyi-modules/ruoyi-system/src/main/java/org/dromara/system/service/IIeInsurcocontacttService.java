package org.dromara.system.service;

import org.dromara.system.domain.IeInsurcocontactt;
import org.dromara.system.domain.vo.IeInsurcocontacttVo;
import org.dromara.system.domain.bo.IeInsurcocontacttBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 保险公司联系人Service接口
 *
 * @author skype
 * @date 2025-03-11
 */
public interface IIeInsurcocontacttService {

    /**
     * 查询保险公司联系人
     *
     * @param PreferOrder 主键
     * @return 保险公司联系人
     */
    IeInsurcocontacttVo queryById(Long PreferOrder);

    /**
     * 分页查询保险公司联系人列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险公司联系人分页列表
     */
    TableDataInfo<IeInsurcocontacttVo> queryPageList(IeInsurcocontacttBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的保险公司联系人列表
     *
     * @param bo 查询条件
     * @return 保险公司联系人列表
     */
    List<IeInsurcocontacttVo> queryList(IeInsurcocontacttBo bo);

    /**
     * 新增保险公司联系人
     *
     * @param bo 保险公司联系人
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInsurcocontacttBo bo);

    /**
     * 修改保险公司联系人
     *
     * @param bo 保险公司联系人
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInsurcocontacttBo bo);

    /**
     * 校验并批量删除保险公司联系人信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeInsurcocontacttBo> IeInsurcocontacttBos);

    boolean updateBatch(List<IeInsurcocontacttBo> IeInsurcocontacttBos);
}
