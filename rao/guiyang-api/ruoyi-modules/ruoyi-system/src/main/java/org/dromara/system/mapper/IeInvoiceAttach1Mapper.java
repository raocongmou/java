package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeInvoiceAttach1;
import org.dromara.system.domain.SysUser;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;

import java.util.List;

/**
 * 单证单据打印Mapper接口
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Mapper
public interface IeInvoiceAttach1Mapper extends BaseMapperPlus<IeInvoiceAttach1, IeInvoiceAttach1Vo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInvoiceAttach1s
     * @return
     */
    boolean saveBatchCom(List<IeInvoiceAttach1> IeInvoiceAttach1s);


    List<IeInvoiceAttach1Vo> getListWithNameC(@Param("invoiceno") String invoiceNo);

    List<IeInvoiceAttach1Vo> selectVoListWithObjname(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoiceAttach1> lqw);
}
