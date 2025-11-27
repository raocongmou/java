package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeLcdoc;
import org.dromara.system.domain.vo.IeLcdocVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 出口信用证Mapper接口
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Mapper
public interface IeLcdocMapper extends BaseMapperPlus<IeLcdoc, IeLcdocVo> {


    IeLcdocVo selectVoByIdEx(@Param("creditNo") String creditNo);

    Page<IeLcdocVo> selectVoPageEx(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeLcdoc> lqw);
}
