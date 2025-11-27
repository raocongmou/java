package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeInvoicespending;
import org.dromara.system.domain.vo.IeInvoicespendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 单证受理主表Mapper接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Mapper
public interface IeInvoicespendingMapper extends BaseMapperPlus<IeInvoicespending, IeInvoicespendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInvoicespendings
     * @return
    */
    boolean saveBatchCom(List<IeInvoicespending> IeInvoicespendings);

    Page<IeInvoicespendingVo> getvInvoiceList(@Param("whereOr") String whereOr,@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoicespending> lqw);
}
