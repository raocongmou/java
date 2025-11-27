package org.dromara.system.service;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeSettlementd;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IeSettlementdBo;
import org.dromara.system.domain.vo.IeSettlementdVo;
import org.dromara.system.domain.vo.IeSettlementsCheckVo;
import org.dromara.system.domain.vo.IeSettlementsVo;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author Xsx
 * @date 2025-01-23
 */
public interface IIeSettlementdService extends IService<IeSettlementd> {

    /**
     * 查询【请填写功能名称】
     *
     * @param Pkdid 主键
     * @return 【请填写功能名称】
     */
    IeSettlementdVo queryById(Long Pkdid);

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    TableDataInfo<IeSettlementdVo> queryPageList(IeSettlementdBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    List<IeSettlementdVo> queryList(IeSettlementdBo bo);

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    Boolean insertByBo(IeSettlementdBo bo);

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    Boolean updateByBo(IeSettlementdBo bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeSettlementdBo> IeSettlementdBos);

    List<IeSettlementdVo> getByFpkid(Long fpkid);

    IeSettlementsVo manage(JSONObject param);

    List<String> confirm(Long pkdid);

    List<String> cancelConfirm(Long pkdid);

    VEmp getEmployee(String employeeno);

    List<String> checkBeforeClaim(IeSettlementsVo ieSettlementsVo);
}
