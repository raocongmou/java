package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.TMiddlegroundConfig;
import org.dromara.system.domain.vo.TMiddlegroundConfigVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 控制台数据权限设置Mapper接口
 *
 * @author Xsx
 * @date 2025-08-06
 */
@Mapper
public interface TMiddlegroundConfigMapper extends BaseMapperPlus<TMiddlegroundConfig, TMiddlegroundConfigVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param TMiddlegroundConfigs
     * @return
    */
    boolean saveBatchCom(List<TMiddlegroundConfig> TMiddlegroundConfigs);

    Page<TMiddlegroundConfigVo> selectVoPageV(@Param("page") Page<Object> build, @Param(Constants.WRAPPER) LambdaQueryWrapper<TMiddlegroundConfig> lqw);
}
