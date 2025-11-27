package org.dromara.system.mapper;

import cn.hutool.core.lang.Dict;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.RolelimitTableandview;
import org.dromara.system.domain.vo.RolelimitTableandviewVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 角色数据权限信息Mapper接口
 *
 * @author Xsx
 * @date 2024-12-16
 */
public interface RolelimitTableandviewMapper extends BaseMapperPlus<RolelimitTableandview, RolelimitTableandviewVo> {
    @DS("")
    List<String> selectRoleTableNameList(String dataName, Long roleId);


    RolelimitTableandviewVo selectVoWithRoleById(@Param(Constants.WRAPPER) Wrapper<RolelimitTableandviewVo> qw1);
}
