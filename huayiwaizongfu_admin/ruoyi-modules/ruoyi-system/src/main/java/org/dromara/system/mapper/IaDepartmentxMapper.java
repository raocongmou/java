package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IaDepartmentx;
import org.dromara.system.domain.vo.IaDepartmentxVo;
import org.dromara.system.domain.vo.OrganizationVo;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author Xsx
 * @date 2025-07-10
 */
@Mapper
public interface IaDepartmentxMapper extends BaseMapperPlus<IaDepartmentx, IaDepartmentxVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IaDepartmentxs
     * @return
    */
    boolean saveBatchCom(List<IaDepartmentx> IaDepartmentxs);

    List<OrganizationVo> tree(@Param("ew") LambdaQueryWrapper<IaDepartmentx> lqw);
}
