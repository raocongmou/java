package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.excelvo.IeInvoicesExcelVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.List;

/**
* @author XSX
* @description 针对表【v_ie_invoices】的数据库操作Mapper
* @createDate 2025-01-06 21:58:43`
* @Entity org.dromara.system.domain.VIeInvoices
*/
@Mapper
public interface VIeInvoicesMapper extends BaseMapperPlus<VIeInvoices, VIeInvoicesVo> {
    Page<VIeInvoicesVo> getvInvoiceList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param("page")
    Page<VIeInvoices> page, @Param(Constants.WRAPPER) Wrapper<VIeInvoices> queryWrapper);

    List<IeInvoicesExcelVo> getExportList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param(Constants.WRAPPER) Wrapper<VIeInvoices> queryWrapper);
}




