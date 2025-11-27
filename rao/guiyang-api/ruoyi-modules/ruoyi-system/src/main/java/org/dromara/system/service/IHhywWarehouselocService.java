package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywWarehouseloc;
import org.dromara.system.domain.bo.HhywProtocollocBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywWarehouselocVo;
import org.dromara.system.domain.bo.HhywWarehouselocBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 仓库主Service接口
 *
 * @author Xsx
 * @date 2025-09-02
 */
public interface IHhywWarehouselocService {

    /**
     * 查询仓库主
     *
     * @param pkid 主键
     * @return 仓库主
     */
    HhywWarehouselocVo queryById(Long pkid);

    /**
     * 分页查询仓库主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 仓库主分页列表
     */
    TableDataInfo<HhywWarehouselocVo> queryPageList(HhywWarehouselocBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的仓库主列表
     *
     * @param bo 查询条件
     * @return 仓库主列表
     */
    List<HhywWarehouselocVo> queryList(HhywWarehouselocBo bo);

    /**
     * 新增仓库主
     *
     * @param bo 仓库主
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywWarehouselocBo bo);

    /**
     * 修改仓库主
     *
     * @param bo 仓库主
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywWarehouselocBo bo);

    /**
     * 校验并批量删除仓库主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywWarehouselocBo> HhywWarehouselocBos);

    HhywWarehouselocVo selectDetail(Long pkid);

    HhywWarehouselocBo add(JSONObject param, boolean b);

    int edit(JSONObject param);

    void AuditPassHandle(spFileaudit spf);
}
