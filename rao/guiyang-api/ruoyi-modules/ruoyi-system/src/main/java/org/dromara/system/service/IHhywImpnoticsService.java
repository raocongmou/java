package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywImpnotics;
import org.dromara.system.domain.bo.HhywCheckinStockBo;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.*;
import org.dromara.system.domain.bo.HhywImpnoticsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 进口信用证Service接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
public interface IHhywImpnoticsService {

    /**
     * 查询进口信用证
     *
     * @param ImpNoticsId 主键
     * @return 进口信用证
     */
    HhywImpnoticsVo queryById(Long ImpNoticsId);

    /**
     * 分页查询进口信用证列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口信用证分页列表
     */
    TableDataInfo<HhywImpnoticsVo> queryPageList(HhywImpnoticsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进口信用证列表
     *
     * @param bo 查询条件
     * @return 进口信用证列表
     */
    List<HhywImpnoticsVo> queryList(HhywImpnoticsBo bo);

    /**
     * 新增进口信用证
     * <p>
     * 进口信用证
     *
     * @return 是否新增成功
     */
    HhywImpnoticsVo insertByBo(JSONObject param);

    /**
     * 修改进口信用证
     * <p>
     * 进口信用证
     *
     * @return 是否修改成功
     */
    HhywImpnoticsVo updateByBo(JSONObject param);

    /**
     * 校验并批量删除进口信用证信息
     * <p>
     * 待删除的主键集合
     * 是否进行有效性校验
     *
     * @return 是否删除成功
     */
    // Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    void deleteWithValidByIds(List<Long> ids);

    boolean insertBatch(List<HhywImpnoticsBo> HhywImpnoticsBos);



    boolean auditcancel(spFileaudit spf, Long userId);


    HhywImpnoticsVo insertByBo1(JSONObject param);

    HhywImpnoticsVo updateByBo1(JSONObject param);

    void deleteWithValidByIds1(JSONObject param);

    HhywImpnoticsVo backfill(JSONObject param);

    HhywImpnoticsVo backfillUpdate(JSONObject param);

    TableDataInfo<HhywImpnoticsVo> getImpnoticsList(int i, HhywImpnoticsBo bo, PageQuery pageQuery);

    HhywImpnoticsVo backfill1(JSONObject param);

    HhywImpnoticsVo backfillUpdate1(JSONObject param);

    TableDataInfo<HhywImpnoticsVo> querySimplePageList(HhywImpnoticsBo bo, PageQuery pageQuery);


    void paymentsBackfill(ErpIePaymentFo detail);

    TableDataInfo<HhywImpnoticsVo> queryUnfinishedItemsPage( HhywImpnoticsBo bo,PageQuery pageQuery);


    TableDataInfo<HhywImpcontractmVo> getDetailByImpordersid(Long impordersid, PageQuery pageQuery);


    void refreshCheckinStatus(Long impnoticsid);

    void AuditPassHandle(spFileaudit spf);

    TableDataInfo<HhywImpnoticsVo> queryPageListEx(HhywImpnoticsBo bo, PageQuery pageQuery);

    boolean checkUser(Map<String, String> map);

    boolean checkUserLC(Map<String, String> map);

    TableDataInfo<HhywImpnoticsVo> queryPageListApply(HhywImpnoticsBo bo, PageQuery pageQuery);

    TableDataInfo<HhywImpnoticsVo> queryPageListApply1(HhywImpnoticsBo bo, PageQuery pageQuery);

    /**
     * 更新进口通知的商品明细的开证状态（或其他状态）
     *
     * @param impNoticsId 主表 ID
     * @param list 子表明细列表（至少包含 pkid）
     */
    void updateDetailOpenStatus(Long impNoticsId, String status,List<HhywCheckinStockBo> list);

    TableDataInfo<HhywImpnoticsVo> queryPageListEx1(HhywImpnoticsBo bo, PageQuery pageQuery);

    /**
     * 根据进口订单ID获取第一条信用证信息
     * @return 信用证信息
     */
    HhywCriditletterVo getFirstCriditByOrderId(JSONObject param);

}


