package org.dromara.system.service;

import org.dromara.system.domain.HrEntrustinfo;
import org.dromara.system.domain.vo.HrEntrustinfoVo;
import org.dromara.system.domain.bo.HrEntrustinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 合作方基本信息Service接口
 *
 * @author Xsx
 * @date 2025-06-17
 */
public interface IHrEntrustinfoService {

    /**
     * 查询合作方基本信息
     *
     * @param sid 主键
     * @return 合作方基本信息
     */
    HrEntrustinfoVo queryById(Long sid);

    /**
     * 分页查询合作方基本信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 合作方基本信息分页列表
     */
    TableDataInfo<HrEntrustinfoVo> queryPageList(HrEntrustinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的合作方基本信息列表
     *
     * @param bo 查询条件
     * @return 合作方基本信息列表
     */
    List<HrEntrustinfoVo> queryList(HrEntrustinfoBo bo);

    /**
     * 新增合作方基本信息
     *
     * @param bo 合作方基本信息
     * @return 是否新增成功
     */
    Boolean insertByBo(HrEntrustinfoBo bo);

    /**
     * 修改合作方基本信息
     *
     * @param bo 合作方基本信息
     * @return 是否修改成功
     */
    Boolean updateByBo(HrEntrustinfoBo bo);

    /**
     * 校验并批量删除合作方基本信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HrEntrustinfoBo> HrEntrustinfoBos);

    HrEntrustinfoVo getinfoByEmployeeID(Long employeeID);
}
