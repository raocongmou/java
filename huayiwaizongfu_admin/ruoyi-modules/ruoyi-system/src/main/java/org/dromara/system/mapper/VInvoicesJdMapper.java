package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.VInvoicesJd;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author XSX
* @description 针对表【v_invoices_jd】的数据库操作Mapper
* @createDate 2025-02-17 11:44:48
* @Entity org.dromara.system.domain.VInvoicesJd
*/
@Mapper
public interface VInvoicesJdMapper extends BaseMapper<VInvoicesJd> {

    Page<VInvoicesJd> selectPageEx(@Param("page") Page<VInvoicesJd> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<VInvoicesJd> ieInvoiceslwq);
}




