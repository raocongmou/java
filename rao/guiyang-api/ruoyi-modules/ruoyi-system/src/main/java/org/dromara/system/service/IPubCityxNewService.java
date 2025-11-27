package org.dromara.system.service;

import org.dromara.system.domain.PubCityxNew;
import org.dromara.system.domain.bo.PubStatexNewBo;
import org.dromara.system.domain.vo.PubCityxNewVo;
import org.dromara.system.domain.bo.PubCityxNewBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内市名称Service接口
 *
 * @author Xsx
 * @date 2025-06-26
 */
public interface IPubCityxNewService {

    /**
     * 查询国内市名称
     *
     * @param CityID 主键
     * @return 国内市名称
     */
    PubCityxNewVo queryById(Long CityID);

    /**
     * 分页查询国内市名称列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内市名称分页列表
     */
    TableDataInfo<PubCityxNewVo> queryPageList(PubCityxNewBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内市名称列表
     *
     * @param bo 查询条件
     * @return 国内市名称列表
     */
    List<PubCityxNewVo> queryList(PubCityxNewBo bo);

    /**
     * 新增国内市名称
     *
     * @param bo 国内市名称
     * @return 是否新增成功
     */
    Boolean insertByBo(PubCityxNewBo bo);

    /**
     * 修改国内市名称
     *
     * @param bo 国内市名称
     * @return 是否修改成功
     */
    Boolean updateByBo(PubCityxNewBo bo);

    /**
     * 校验并批量删除国内市名称信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubCityxNewBo> PubCityxNewBos);

    List<PubCityxNewVo> queryListByStatename(PubStatexNewBo statexbo, PubCityxNewBo cityxNewBo);
}
