package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.SysMenu;
import org.dromara.system.domain.SysMenuCustom;
import org.dromara.system.domain.bo.SysMenuCustomBo;
import org.dromara.system.domain.vo.SysMenuCustomVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.HashMap;
import java.util.List;

/**
 * 常用菜单Mapper接口
 *
 * @author LionLi
 * @date 2024-12-11
 */
public interface SysMenuCustomMapper extends BaseMapperPlus<SysMenuCustom, SysMenuCustomVo> {

    IPage<SysMenuCustomVo> selectMenuCustomList(IPage<SysMenuCustomVo> page, @Param(Constants.WRAPPER) Wrapper<SysMenuCustom> queryWrapper);
    List<HashMap<String,Object>> selectListByparent(@Param(Constants.WRAPPER) Wrapper<HashMap<String,Object>> queryWrapper);

}
