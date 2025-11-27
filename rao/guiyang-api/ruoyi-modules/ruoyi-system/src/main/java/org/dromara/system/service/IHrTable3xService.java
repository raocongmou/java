package org.dromara.system.service;

import cn.hutool.core.lang.Dict;
import org.dromara.system.domain.HrTable3x;
import org.dromara.system.domain.vo.HrTable3xVo;
import org.dromara.system.domain.bo.HrTable3xBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.SysDictDataVo;

import java.util.Collection;
import java.util.List;

/**
 * 用户属性Service接口
 *
 * @author Xsx
 * @date 2025-02-26
 */
public interface IHrTable3xService {

    /**
     * 查询用户属性
     *
     * @param RefID 主键
     * @return 用户属性
     */
    HrTable3xVo queryById(Long RefID);

    /**
     * 分页查询用户属性列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户属性分页列表
     */
    TableDataInfo<HrTable3xVo> queryPageList(HrTable3xBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户属性列表
     *
     * @param bo 查询条件
     * @return 用户属性列表
     */
    List<HrTable3xVo> queryList(HrTable3xBo bo);

    /**
     * 新增用户属性
     *
     * @param bo 用户属性
     * @return 是否新增成功
     */
    Boolean insertByBo(HrTable3xBo bo);

    /**
     * 修改用户属性
     *
     * @param bo 用户属性
     * @return 是否修改成功
     */
    Boolean updateByBo(HrTable3xBo bo);

    /**
     * 校验并批量删除用户属性信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HrTable3xBo> HrTable3xBos);

    List<SysDictDataVo> queryPageListByType(String dictType);

    List<Dict> getJobPostX();
}
