package org.dromara.system.mapper;

import cn.hutool.core.lang.Dict;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.domain.vo.IaEmployeexVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.OrganizationVo;

import java.util.List;

/**
 * 用户信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Mapper
public interface IaEmployeexMapper extends BaseMapperPlus<IaEmployeex, IaEmployeexVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IaEmployeexs
     * @return
    */
    boolean saveBatchCom(List<IaEmployeex> IaEmployeexs);

    List<IaEmployeex> selectListForPay(Page<IaEmployeex> page, @Param("bean") BaseValueCondition baseValueCondition);

    @InterceptorIgnore(tenantLine = "true", dataPermission = "false")
    Page<Dict> exportkehu(@Param(Constants.WRAPPER) Wrapper<VEmp> queryWrapper,@Param("page") Page<VEmp> page);


    Page<IaEmployeexVo> selectVoPageParse(@Param("page") Page<IaEmployeex> page,@Param(Constants.WRAPPER) LambdaQueryWrapper<IaEmployeex> lqw);
}
