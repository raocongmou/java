package org.dromara.system.service;

import org.dromara.system.domain.HhywImpnoticinfo;
import org.dromara.system.domain.vo.HhywImpnoticinfoVo;
import org.dromara.system.domain.bo.HhywImpnoticinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 联系信息明细表Service接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
public interface IHhywImpnoticinfoService {

    /**
     * 查询联系信息明细表
     *
     * @param pkid 主键
     * @return 联系信息明细表
     */
    HhywImpnoticinfoVo queryById(Long pkid);

    /**
     * 分页查询联系信息明细表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 联系信息明细表分页列表
     */
    TableDataInfo<HhywImpnoticinfoVo> queryPageList(HhywImpnoticinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的联系信息明细表列表
     *
     * @param bo 查询条件
     * @return 联系信息明细表列表
     */
    List<HhywImpnoticinfoVo> queryList(HhywImpnoticinfoBo bo);

    /**
     * 新增联系信息明细表
     *
     * @param bo 联系信息明细表
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpnoticinfoBo bo);

    /**
     * 修改联系信息明细表
     *
     * @param bo 联系信息明细表
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpnoticinfoBo bo);

    /**
     * 校验并批量删除联系信息明细表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpnoticinfoBo> HhywImpnoticinfoBos);
}
