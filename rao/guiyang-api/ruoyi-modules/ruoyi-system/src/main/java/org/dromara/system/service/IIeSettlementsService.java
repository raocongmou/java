package org.dromara.system.service;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeSettlements;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IeSettlementsBo;
import org.dromara.system.domain.vo.IeSettlementsCheckVo;
import org.dromara.system.domain.vo.IeSettlementsLingyongExportVO;
import org.dromara.system.domain.vo.IeSettlementsVo;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 收汇水单Service接口
 *
 * @author Xsx
 * @date 2025-01-16
 */
public interface IIeSettlementsService extends IService<IeSettlements> {

    /**
     * 查询收汇水单
     *
     * @param pkid 主键
     * @return 收汇水单
     */
    IeSettlementsVo queryById(Long pkid);

    /**
     * 获取水单编号
     */
    String getNextNo();

    /**
     * 分页查询收汇水单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 收汇水单分页列表
     */
    TableDataInfo<IeSettlementsVo> queryPageList(IeSettlementsBo bo, PageQuery pageQuery);

    TableDataInfo<IeSettlementsVo> queryPageListForLingyong(IeSettlementsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的收汇水单列表
     *
     * @param bo 查询条件
     * @return 收汇水单列表
     */
    List<IeSettlementsVo> queryList(IeSettlementsBo bo);

    /**
     * 新增收汇水单
     *
     * @param param 收汇水单
     * @return 是否新增成功
     */
    IeSettlements insertByBo(JSONObject param);

    /**
     * 修改收汇水单
     *
     * @param param 收汇水单
     * @return 是否修改成功
     */
    IeSettlementsVo updateByBo(JSONObject param);

    /**
     * 更新折汇汇率
     */
    void updateRate(IeSettlements settlements);

    /**
     * 校验并批量删除收汇水单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeSettlementsBo> IeSettlementsBos);

    void audit(IeSettlements settlements);

    void cancelAudit(IeSettlements settlements);

    VEmp getEmployeeInfo(Long empId);

    List<IeSettlementsCheckVo> beforeSaveCheck(JSONObject param);

    BigDecimal calcRelamount(JSONObject param);

    /**
     * 更新涉敏文件齐全标识
     */
    void updateControl3(Long pkid);

    String getJiehuiFlag(JSONObject param);

    BigDecimal rateCheck(IeSettlements settlements);

    List<IeSettlementsLingyongExportVO> exportLingyong(IeSettlementsBo bo);

    boolean checkUser(Map<String, String> map);
}
