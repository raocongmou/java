package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeInvoiceAttach1pending;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;
import org.dromara.system.domain.vo.IeInvoiceAttach1pendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 单据打印Mapper接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Mapper
public interface IeInvoiceAttach1pendingMapper extends BaseMapperPlus<IeInvoiceAttach1pending, IeInvoiceAttach1pendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInvoiceAttach1pendings
     * @return
    */
    boolean saveBatchCom(List<IeInvoiceAttach1pending> IeInvoiceAttach1pendings);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    List<IeInvoiceAttach1pendingVo> selectVoListWithObjname(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoiceAttach1pending> lqw);
}
