package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.*;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 出口结算单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Mapper
public interface IeJiesuanSMapper extends BaseMapperPlus<IeJiesuanS, IeJiesuanSVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeJiesuanSs
     * @return
    */
    boolean saveBatchCom(List<IeJiesuanS> IeJiesuanSs);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<VIeInvoicesVo> getInvoList(@Param(Constants.WRAPPER) Wrapper<IeInvoices> lqw, @Param("page") Page<IeInvoices> page, @Param("userId") Long userId);

    Page<IeJiesuanSVo> getJiesuanList(@Param("fields") String field,@Param("whereOr") String whereOr,@Param("page") Page<IeJiesuanS> page,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeJiesuanS> jiesuanSLambdaQueryWrapper);

    IeJiesuanSVo queryById(@Param("sid") Long sid);

    Page<LinkedHashMap<String, Object>> kaipiaolist(@Param("InvoiceNo") String InvoiceNo, @Param("page") Page<HashMap<String, Object>> page);
    List<LinkedHashMap<String, Object>> kaipiaolist(@Param("InvoiceNo") String InvoiceNo);

    List<LinkedHashMap<String, Object>> getGongsi(@Param("InvoiceNo") String invoiceNo);

    Page<HashMap<String, Object>> fkxxlistforadd(@Param("ieInvoices") IeInvoices ieInvoices, @Param("page") Page<HashMap<String, Object>> page, @Param(Constants.WRAPPER) QueryWrapper<java.lang.Object> qw);

    Page<LinkedHashMap<String, Object>> feiyonglist(@Param("InvoiceNo") String invoiceNo,@Param("page") Page<HashMap<String, Object>> page);

    List<LinkedHashMap<String, Object>> qitafeiyong(@Param("InvoiceNo") String invoiceNo);

    Double getTsAmount(@Param("bgdh") String bgdh);


    List<LinkedHashMap<String, Object>> spIeWtfWlzNew(@Param("EmployeeId") Integer employeeId);

    List<LinkedHashMap<String, Object>> spIeInvoiceWlz(Integer employeeId);

    Double sumTaxamt(@Param("bgdh") String bgdh);

    Double sumTaxamount(@Param("invoiceno") String invoiceno, @Param("bgdh") String bgdh);

    List<LinkedHashMap<String, Object>> checkfenkongdan(String invoiceno);

    List<LinkedHashMap<String, Object>> checkpaystatus(String invoiceno);

    List<HashMap<String, Object>> checkshuidan(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeSettlementm> lqw);

    List<HashMap<String, Object>> checkfukuan(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeSettlementm> lqw);
    List<HashMap<String, Object>> checkfukuanForAudit(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeSettlementm> lqw);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HashMap<String, Object> initxinwlz(@Param("EmployeeId") Integer EmployeeId,@Param("type") String type);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HashMap<String, Double> getSumData(@Param("filed") String filed,@Param(Constants.WRAPPER) LambdaQueryWrapper<XinwlzJiesuan> lqw);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    HashMap<String, Double> getSumDataAll(@Param("filed") String filed,@Param(Constants.WRAPPER) LambdaQueryWrapper<XinwlzJiesuan> lqw);

    Page<IeConsignJzdetail> getJiezhuan(@Param(Constants.WRAPPER) LambdaQueryWrapper<VEmp> lqw,@Param("page") Page<IeConsignJzdetail> pagebuild);


}
