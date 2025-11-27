package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.ErpImWareInRefOrderItem;
import org.dromara.system.domain.HhywImpcontractm;
import org.dromara.system.domain.HhywImpnotics;
import org.dromara.system.domain.HrEmployeex;
import org.dromara.system.domain.bo.HhywImpnoticsBo;
import org.dromara.system.domain.condition.ImWareInRefOrderCondition;
import org.dromara.system.domain.vo.HhywImpnoticmVo;
import org.dromara.system.domain.vo.HhywImpnoticsVo;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

/**
 * 进口信用证Mapper接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Mapper
public interface HhywImpnoticsMapper extends BaseMapperPlus<HhywImpnotics, HhywImpnoticsVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpnoticss
     * @return
     */
    boolean saveBatchCom(@Param("list") List<HhywImpnotics> HhywImpnoticss);

    String selectEmpnameByEmpid(@Param("empid") Long empid);

    List<HrEmployeex> selectEmpnamesByEmpids(@Param("empids") Collection<Long> empids);

    Page<HhywImpnoticsVo> selectVoPageEx(
        @Param("fields") String fields,
        @Param("whereOr") String whereOr,
        @Param("page") Page<HhywImpnotics> page,
        @Param("bo") HhywImpnoticsBo bo,
        @Param(Constants.WRAPPER) Wrapper<HhywImpnotics> queryWrapper
    );


//    HhywImpcontractm selectByOrdermidAndPdtid(@Param("ordermid") Long ordermid, @Param("pdtid") String pdtid);

    List<HhywImpcontractm> selectByImpordersid(@Param("impordersid") Long impordersid);

    BigDecimal sumInQnttyPiece(@Param("ordermid") Long ordermid, @Param("pdtid") String pdtid, @Param("impnoticmid") String Impnoticmid);


    Page<HhywImpnoticmVo> selectUnfinishedItemsPage(Page<Object> build, Long impnoticsid);

    BigDecimal sumTotalPriceByOrderId(Long docid);

    BigDecimal sumInByDetailId(Long mid);

    BigDecimal sumUnconfirmByDetailId(Long mid);

    List<HhywImpnoticmVo> getPdtInfoByImpordersid(@Param("impordersid") Long impordersid);

    /**
     *   入库单选择上游单据 即进口定单 子表主表混合查询
     * @param imWareInRefOrderCondition
     * @return
     */
    Page<ErpImWareInRefOrderItem> selectWareInRefOrder(@Param("page") Page<ErpImWareInRefOrderItem> page, @Param("bean") ImWareInRefOrderCondition imWareInRefOrderCondition);

    List<HhywImpnoticsVo> selectVoListWithJoin(LambdaQueryWrapper<HhywImpnotics> lqw);

    String selectEmpNameByEmployeeId(Long employeeId);


}
