package org.dromara.system.modules.scheduled.task.mapper;


import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
@DS("kingbase")
public interface BigScreenDataRefreshMapper {



    @Select("call p_refresh_datav('');")
    public void refresh();

}
