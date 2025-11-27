package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IePoinvoices;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.vo.IePoinvoicesVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 采购发票登记Mapper接口
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Mapper
public interface IePoinvoicesMapper extends BaseMapperPlus<IePoinvoices, IePoinvoicesVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePoinvoicess
     * @return
    */
    boolean saveBatchCom(List<IePoinvoices> IePoinvoicess);

    Page<IePoinvoicesVo> getvPageList(@Param("fields") String fields, @Param("whereOr") String whereOr, @Param("page")
    Page<VIeInvoices> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<IePoinvoices> lqw);
}
