package org.dromara.system.service;

import org.dromara.system.domain.IePocontactinfo;
import org.dromara.system.domain.vo.IePocontactinfoVo;
import org.dromara.system.domain.bo.IePocontactinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内采购合同-联系信息Service接口
 *
 * @author Xsx
 * @date 2025-01-17
 */
public interface IIePocontactinfoService {

    /**
     * 查询国内采购合同-联系信息
     *
     * @param POContactInfoID 主键
     * @return 国内采购合同-联系信息
     */
    IePocontactinfoVo queryById(Long POContactInfoID);

    /**
     * 分页查询国内采购合同-联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-联系信息分页列表
     */
    TableDataInfo<IePocontactinfoVo> queryPageList(IePocontactinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内采购合同-联系信息列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-联系信息列表
     */
    List<IePocontactinfoVo> queryList(IePocontactinfoBo bo);

    /**
     * 新增国内采购合同-联系信息
     *
     * @param bo 国内采购合同-联系信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IePocontactinfoBo bo);

    /**
     * 修改国内采购合同-联系信息
     *
     * @param bo 国内采购合同-联系信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IePocontactinfoBo bo);

    /**
     * 校验并批量删除国内采购合同-联系信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IePocontactinfoBo> IePocontactinfoBos);
}
