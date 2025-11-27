package org.dromara.system.service;

import org.dromara.system.domain.IeInsurratet;
import org.dromara.system.domain.vo.IeInsurratetVo;
import org.dromara.system.domain.bo.IeInsurratetBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 保险公司保险费率Service接口
 *
 * @author skype
 * @date 2025-03-10
 */
public interface IIeInsurratetService {

    /**
     * 查询保险公司保险费率
     *
     * @param InsurRateID 主键
     * @return 保险公司保险费率
     */
    IeInsurratetVo queryById(Long InsurRateID);

    /**
     * 分页查询保险公司保险费率列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险公司保险费率分页列表
     */
    TableDataInfo<IeInsurratetVo> queryPageList(IeInsurratetBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的保险公司保险费率列表
     *
     * @param bo 查询条件
     * @return 保险公司保险费率列表
     */
    List<IeInsurratetVo> queryList(IeInsurratetBo bo);

    /**
     * 新增保险公司保险费率
     *
     * @param bo 保险公司保险费率
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInsurratetBo bo);

    /**
     * 修改保险公司保险费率
     *
     * @param bo 保险公司保险费率
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInsurratetBo bo);

    /**
     * 校验并批量删除保险公司保险费率信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeInsurratetBo> IeInsurratetBos);

    boolean updateBatch(List<IeInsurratetBo> updateRateList);
}
