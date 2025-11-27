package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.VStatInvinfo;
import org.dromara.system.domain.vo.VStatInvinfoVo;
import org.dromara.system.domain.bo.VStatInvinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 开票信息Service接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
public interface IVStatInvinfoService {

    /**
     * 查询开票信息
     *
     * @param id 主键
     * @return 开票信息
     */
    VStatInvinfoVo queryById(Long id);

    /**
     * 分页查询开票信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 开票信息分页列表
     */
    TableDataInfo<VStatInvinfoVo> queryPageList(VStatInvinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的开票信息列表
     *
     * @param bo 查询条件
     * @return 开票信息列表
     */
    List<VStatInvinfoVo> queryList(VStatInvinfoBo bo);

    /**
     * 新增开票信息
     *
     * @param bo 开票信息
     * @return 是否新增成功
     */
    Boolean insertByBo(VStatInvinfoBo bo);

    /**
     * 修改开票信息
     *
     * @param bo 开票信息
     * @return 是否修改成功
     */
    Boolean updateByBo(VStatInvinfoBo bo);

    /**
     * 校验并批量删除开票信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<VStatInvinfoBo> VStatInvinfoBos);

    TableDataInfo<JSONObject> querynokplist(JSONObject bo, PageQuery pageQuery);

}
