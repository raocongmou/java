package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.IeFinancManagementsBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeFinancManagementsVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 融资管理主Service接口
 *
 * @author Xsx
 * @date 2025-01-24
 */
public interface IIeFinancManagementsService {

    /**
     * 查询融资管理主
     *
     * @param pkid 主键
     * @return 融资管理主
     */
    IeFinancManagementsVo queryById(Long pkid);

    boolean checkUser(Map<String, String> map);

    /**
     * 分页查询融资管理主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 融资管理主分页列表
     */
    TableDataInfo<IeFinancManagementsVo> queryPageList(IeFinancManagementsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的融资管理主列表
     *
     * @param bo 查询条件
     * @return 融资管理主列表
     */
    List<IeFinancManagementsVo> queryList(IeFinancManagementsBo bo);

    /**
     * 新增融资管理主
     *
     * @param bo 融资管理主
     * @return 是否新增成功
     */
    Map<String,Object> insertByBo(JSONObject param);

    /**
     * 修改融资管理主
     *
     * @param bo 融资管理主
     * @return 是否修改成功
     */
    Map<String,Object> updateByBo(JSONObject param);

    /**
     * 校验并批量删除融资管理主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    void deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeFinancManagementsBo> IeFinancManagementsBos);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);
}
