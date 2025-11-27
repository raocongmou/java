package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.dromara.system.domain.HhywImpinvSettles;
import org.dromara.system.domain.HhywWarehouses;
import org.dromara.system.domain.IePayments;
import org.dromara.system.domain.bo.HhywImpinvSettlesBo;
import org.dromara.system.domain.vo.*;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 代理进口结算单主表Mapper接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Mapper

public interface HhywImpinvSettlesMapper extends BaseMapperPlus<HhywImpinvSettles, HhywImpinvSettlesVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpinvSettless
     * @return
    */
    boolean saveBatchCom(List<HhywImpinvSettles> HhywImpinvSettless);

    Page<HhywImpinvSettlesVo> selectVoPageEx(
        @Param("fields") String fields,
        @Param("whereOr") String whereOr,
        @Param("page") Page<HhywImpinvSettles> page,
        @Param("bo") HhywImpinvSettlesBo bo,
        @Param(Constants.WRAPPER) Wrapper<HhywImpinvSettles> queryWrapper
    );

    BigDecimal sumAmountByOrderno(@Param("docid") Long docid,@Param("objectno") String objectno);

    BigDecimal sumTotalPriceByOrderno(@Param("docid") Long docid,@Param("objectno") String objectno);

    List<IePayments> selectByOrderno(@Param("docid") Long docid);

    BigDecimal sumPayAmountByOrderno(@Param("docid") Long docid);

    //商品信息
    List<HhywImpinvSetPdtVo> selectItemListByOrderno(@Param("docid") Long docid);
    //收款登记
    List<HhywImpinvSetRecVo> selectRecListByOrderno(@Param("docid") Long docid);

    List<HhywImpinvSetPayfeeVo> selectPayfeeListByOrderno(@Param("docid") Long docid);

    List<HhywImpinvSetWareVo> selectWareListByOrderno(@Param("list") List<Long> expNoticsIds);

    Map<String, BigDecimal> sumDueSumAndAmountByOrderid(@Param("docid") Long docid);

    List<HhywImpinvSettlesVo> selectVoListEx(
        @Param("queryWrapper") Wrapper<HhywImpinvSettles> queryWrapper
    );

    BigDecimal selectJsslBySettleid(@Param("settleid") Long docid);

    Long selectExpNoticsIdByImpordersid(@Param("docid")Long impordersid);


    BigDecimal selectExchRateByOrderno(Long impordersid);

    Long selectDocidBySettleid(Long settleId);

    Map<String, Object> selectTaxAmountByImpordersid(@Param("impordersid") Long impordersid);

    BigDecimal sumFyAmountByDocid(@Param("docid") Long docid);

    List<Long> selectExpNoticsIdsByImpordersid(Long impordersid);

    Long selectSettleidByImpordersid(Long impordersid);

    String selectPdtNamesBySettleId(@Param("settleId") Long settleId);

    List<HhywImpinvSetPayfeeVo> selectAllPayfeeListByOrderno(Long impordersid);

    BigDecimal sumFkjeByImpordersid(Long impordersid);

    BigDecimal sumYsjeByImpordersid(Long impordersid);

    Map<String, Object> selectEmpInfoByEmployeeId(@Param("employeeId") Long employeeId);

    String selectTenantIdByEmployeeId(@Param("employeeid") String employeeid);

    Map<String, Object> selectEmpInfoByEmployeeIdEX(Long employeeId);
}
