package org.dromara.system.service;

import org.dromara.system.domain.vo.IeInsurCoTVo;
import org.dromara.system.domain.bo.IeInsurCoTBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 保险公司Service接口
 *
 * @author skype
 * @date 2025-02-17
 */
public interface IIeInsurCoTService {

    /**
     * 查询保险公司
     *
     * @param InsurCoNo 主键
     * @return 保险公司
     */
    IeInsurCoTVo queryById(String InsurCoNo);

    /**
     * 分页查询保险公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险公司分页列表
     */
    TableDataInfo<IeInsurCoTVo> queryPageList(IeInsurCoTBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的保险公司列表
     *
     * @param bo 查询条件
     * @return 保险公司列表
     */
    List<IeInsurCoTVo> queryList(IeInsurCoTBo bo);

    /**
     * 新增保险公司
     *
     * @param bo 保险公司
     * @return 是否新增成功
     */
    String insertByBo(IeInsurCoTBo bo);

    /**
     * 修改保险公司
     *
     * @param bo 保险公司
     * @return 是否修改成功
     */
    String updateByBo(IeInsurCoTBo bo);

    /**
     * 校验并批量删除保险公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeInsurCoTBo> IeInsurCoTBos);
}
