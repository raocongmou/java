package org.dromara.system.service;

import org.dromara.system.domain.HrWorkexperience;
import org.dromara.system.domain.vo.HrWorkexperienceVo;
import org.dromara.system.domain.bo.HrWorkexperienceBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 合作方资料Service接口
 *
 * @author Xsx
 * @date 2025-06-17
 */
public interface IHrWorkexperienceService {

    /**
     * 查询合作方资料
     *
     * @param WorkExperienceID 主键
     * @return 合作方资料
     */
    HrWorkexperienceVo queryById(Long WorkExperienceID);

    /**
     * 分页查询合作方资料列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 合作方资料分页列表
     */
    TableDataInfo<HrWorkexperienceVo> queryPageList(HrWorkexperienceBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的合作方资料列表
     *
     * @param bo 查询条件
     * @return 合作方资料列表
     */
    List<HrWorkexperienceVo> queryList(HrWorkexperienceBo bo);

    /**
     * 新增合作方资料
     *
     * @param bo 合作方资料
     * @return 是否新增成功
     */
    Boolean insertByBo(HrWorkexperienceBo bo);

    /**
     * 修改合作方资料
     *
     * @param bo 合作方资料
     * @return 是否修改成功
     */
    Boolean updateByBo(HrWorkexperienceBo bo);

    /**
     * 校验并批量删除合作方资料信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HrWorkexperienceBo> HrWorkexperienceBos);

    void deleteByempIds(List<Long> EmployeeIDs);
}
