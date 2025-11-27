package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.VAdmin;


/**
* @author XSX
* @description 针对表【v_admin】的数据库操作Mapper
* @createDate 2024-12-31 14:50:11
* @Entity org.dromara.system.domain.VAdmin
*/
@Mapper
public interface VAdminMapper extends BaseMapper<VAdmin> {

}




