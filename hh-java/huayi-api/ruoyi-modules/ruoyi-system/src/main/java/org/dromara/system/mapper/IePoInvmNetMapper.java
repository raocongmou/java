package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IePoInvmNet;
import org.dromara.system.domain.form.ErpIePoInvm2Vo;

import java.util.List;

@DS("sqlserverdb")
@Mapper
public interface IePoInvmNetMapper extends BaseMapper<IePoInvmNet> {



}
