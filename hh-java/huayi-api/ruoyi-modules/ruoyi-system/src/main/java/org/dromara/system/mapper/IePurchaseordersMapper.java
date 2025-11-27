package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.system.domain.IePurchaseorders;
import org.dromara.system.domain.IeVPurchaseOrderS;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.excelvo.IeInvoicesExcelVo;
import org.dromara.system.domain.excelvo.IePurchaseordersExcelVo;
import org.dromara.system.domain.vo.IePurchaseordersVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.IeVPurchaseOrderSVO;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.List;

/**
 * 国内采购合同Mapper接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Mapper
@DS("sqlserverdb")
public interface IePurchaseordersMapper extends BaseMapperPlus<IePurchaseorders, IePurchaseordersVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePurchaseorderss
     * @return
    */
//    boolean saveBatchCom(List<IePurchaseorders> IePurchaseorderss);
    List<IePurchaseordersExcelVo> getExportList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param(Constants.WRAPPER) Wrapper<IeVPurchaseOrderS> queryWrapper);
    Page<IePurchaseordersVo> getvPurchaaseordersList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param("page")
    Page<IePurchaseorders> page, @Param(Constants.WRAPPER) Wrapper<IeVPurchaseOrderS> queryWrapper);

}
