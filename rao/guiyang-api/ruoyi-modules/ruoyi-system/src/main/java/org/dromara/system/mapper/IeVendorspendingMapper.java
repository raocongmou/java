package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeVendorspending;
import org.dromara.system.domain.vo.IeVendorsVo;
import org.dromara.system.domain.vo.IeVendorspendingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品准入主表Mapper接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Mapper
public interface IeVendorspendingMapper extends BaseMapperPlus<IeVendorspending, IeVendorspendingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorspendings
     * @return
    */
    boolean saveBatchCom(List<IeVendorspending> IeVendorspendings);

    Page<IeVendorspendingVo> selectVoPageEx(Page<Object> build, LambdaQueryWrapper<IeVendorspending> lqw);

    Page<IeVendorspendingVo> queryPageListV(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeVendorspending> lqw);
}
