package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeVendors;
import org.dromara.system.domain.vo.IeVendorsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内公司Mapper接口
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Mapper
public interface IeVendorsMapper extends BaseMapperPlus<IeVendors, IeVendorsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorss
     * @return
    */
    boolean saveBatchCom(List<IeVendors> IeVendorss);

    Page<IeVendorsVo> queryPageListV(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeVendors> lqw);

    IeVendorsVo queryVoOne(String vendorNo);
    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<IeVendorsVo> queryPageListByPurchase(@Param("sd01") String sd01 ,@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeVendors> lqw);

    int selectCountByRiskBasedata(String coname);

    int selectCountByPurchaseOrder(String vendorno);


    int selectCountByPoinvoiceS(String vendorno);
}
