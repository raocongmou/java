package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywImpinvSettles;
import org.dromara.system.domain.bo.HhywImpnoticsBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywImpinvSettlesVo;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.HhywImpnoticsVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 代理进口结算单主表Service接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
public interface IHhywImpinvSettlesService {

    /**
     * 查询代理进口结算单主表
     *
     * @param pkid 主键
     * @return 代理进口结算单主表
     */
    HhywImpinvSettlesVo queryById(Long pkid);

    /**
     * 分页查询代理进口结算单主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 代理进口结算单主表分页列表
     */
    TableDataInfo<HhywImpinvSettlesVo> queryPageList(HhywImpinvSettlesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的代理进口结算单主表列表
     *
     * @param bo 查询条件
     * @return 代理进口结算单主表列表
     */
    List<HhywImpinvSettlesVo> queryList(HhywImpinvSettlesBo bo);

    /**
     * 新增代理进口结算单主表
     *
     * @param
     * @return 是否新增成功
     */
    HhywImpinvSettlesVo insertByBo(JSONObject param);

    /**
     * 修改代理进口结算单主表
     *
     *代理进口结算单主表
     * @return 是否修改成功
     */
    HhywImpinvSettlesVo updateByBo(JSONObject param);


    void deleteWithValidByIds(List<Long> pkids);

    boolean insertBatch(List<HhywImpinvSettlesBo> HhywImpinvSettlesBos);

    TableDataInfo<HhywImpinvSettlesVo> getSettlesList(int i, HhywImpinvSettlesBo bo, PageQuery pageQuery);

    Map<String, Object> getFinanceAmountsByDocid(JSONObject param);

     Map<String, Object> getRefSubListByDocno(JSONObject param);

    TableDataInfo<HhywImpinvSettlesVo> selectVoListEx(HhywImpinvSettlesBo bo, PageQuery pageQuery);

    void AuditPassHandle(spFileaudit spf);

    void AuditCancelHandle(spFileaudit spf);

    boolean checkUser(Map<String, String> map);
    /**
     * 刷新主表 feeamount 字段（根据付款子表的 amount2 汇总）
     * @param docid 进口订单ID
     */
//    void refreshFeeAmountByDocid(Long docid);


}
