package org.dromara.system.service;

import org.dromara.system.domain.HhywEmpcontactinfo;
import org.dromara.system.domain.vo.HhywEmpcontactinfoVo;
import org.dromara.system.domain.bo.HhywEmpcontactinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 联系信息Service接口
 *
 * @author Xsx
 * @date 2025-11-11
 */
public interface IHhywEmpcontactinfoService {

    /**
     * 查询联系信息
     *
     * @param pkId 主键
     * @return 联系信息
     */
    HhywEmpcontactinfoVo queryById(Long pkId);

    /**
     * 分页查询联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 联系信息分页列表
     */
    TableDataInfo<HhywEmpcontactinfoVo> queryPageList(HhywEmpcontactinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的联系信息列表
     *
     * @param bo 查询条件
     * @return 联系信息列表
     */
    List<HhywEmpcontactinfoVo> queryList(HhywEmpcontactinfoBo bo);

    /**
     * 新增联系信息
     *
     * @param bo 联系信息
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywEmpcontactinfoBo bo);

    /**
     * 修改联系信息
     *
     * @param bo 联系信息
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywEmpcontactinfoBo bo);

    /**
     * 校验并批量删除联系信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywEmpcontactinfoBo> HhywEmpcontactinfoBos);

    void updateList(ArrayList<HhywEmpcontactinfoBo> empcontactinfoBos);

    void removeallByEmpordersids(Long[] empOrderSids);

    List<HhywEmpcontactinfoVo> getDetailByImpordersid(Long empordersid);
}
