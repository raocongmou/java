package org.dromara.system.service;

import org.dromara.system.domain.PubCityx;
import org.dromara.system.domain.vo.PubCityxVo;
import org.dromara.system.domain.bo.PubCityxBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 城市信息Service接口
 *
 * @author Xsx
 * @date 2025-03-17
 */
public interface IPubCityxService {

    /**
     * 查询城市信息
     *
     * @param CityID 主键
     * @return 城市信息
     */
    PubCityxVo queryById(Long CityID);

    /**
     * 分页查询城市信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 城市信息分页列表
     */
    TableDataInfo<PubCityxVo> queryPageList(PubCityxBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的城市信息列表
     *
     * @param bo 查询条件
     * @return 城市信息列表
     */
    List<PubCityxVo> queryList(PubCityxBo bo);

    /**
     * 新增城市信息
     *
     * @param bo 城市信息
     * @return 是否新增成功
     */
    Boolean insertByBo(PubCityxBo bo);

    /**
     * 修改城市信息
     *
     * @param bo 城市信息
     * @return 是否修改成功
     */
    Boolean updateByBo(PubCityxBo bo);

    /**
     * 校验并批量删除城市信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubCityxBo> PubCityxBos);
}
