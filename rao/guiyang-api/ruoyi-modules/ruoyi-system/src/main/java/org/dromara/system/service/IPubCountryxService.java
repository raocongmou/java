package org.dromara.system.service;

import org.dromara.system.domain.PubCountryx;
import org.dromara.system.domain.vo.PubCountryxVo;
import org.dromara.system.domain.bo.PubCountryxBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国家地区Service接口
 *
 * @author Xsx
 * @date 2025-01-12
 */
public interface IPubCountryxService {

    /**
     * 查询国家地区
     *
     * @param CountryID 主键
     * @return 国家地区
     */
    PubCountryxVo queryById(Long CountryID);

    /**
     * 分页查询国家地区列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国家地区分页列表
     */
    TableDataInfo<PubCountryxVo> queryPageList(PubCountryxBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国家地区列表
     *
     * @param bo 查询条件
     * @return 国家地区列表
     */
    List<PubCountryxVo> queryList(PubCountryxBo bo);

    /**
     * 新增国家地区
     *
     * @param bo 国家地区
     * @return 是否新增成功
     */
    Boolean insertByBo(PubCountryxBo bo);

    /**
     * 修改国家地区
     *
     * @param bo 国家地区
     * @return 是否修改成功
     */
    Boolean updateByBo(PubCountryxBo bo);

    /**
     * 校验并批量删除国家地区信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubCountryxBo> PubCountryxBos);
}
