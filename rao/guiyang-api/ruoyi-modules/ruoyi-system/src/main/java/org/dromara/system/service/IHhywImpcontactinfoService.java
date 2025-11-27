package org.dromara.system.service;

import org.dromara.system.domain.HhywImpcontactinfo;
import org.dromara.system.domain.vo.HhywImpcontactinfoVo;
import org.dromara.system.domain.bo.HhywImpcontactinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 联系信息明细Service接口
 *
 * @author Xsx
 * @date 2025-08-22
 */
public interface IHhywImpcontactinfoService {

    /**
     * 查询联系信息明细
     *
     * @param pkid 主键
     * @return 联系信息明细
     */
    HhywImpcontactinfoVo queryById(Long pkid);

    /**
     * 分页查询联系信息明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 联系信息明细分页列表
     */
    TableDataInfo<HhywImpcontactinfoVo> queryPageList(HhywImpcontactinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的联系信息明细列表
     *
     * @param bo 查询条件
     * @return 联系信息明细列表
     */
    List<HhywImpcontactinfoVo> queryList(HhywImpcontactinfoBo bo);

    /**
     * 新增联系信息明细
     *
     * @param bo 联系信息明细
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpcontactinfoBo bo);

    /**
     * 修改联系信息明细
     *
     * @param bo 联系信息明细
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpcontactinfoBo bo);

    /**
     * 校验并批量删除联系信息明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<HhywImpcontactinfoBo> HhywImpcontactinfoBos);

    HhywImpcontactinfoVo selectDetail(Long pkid);

    List<HhywImpcontactinfoVo> getDetailByImpordersid(Long impordersid);

    void updateList(ArrayList<HhywImpcontactinfoBo> impcontactinfoBos);

    void removeallByImpordersids(String[] impordersids);
}
