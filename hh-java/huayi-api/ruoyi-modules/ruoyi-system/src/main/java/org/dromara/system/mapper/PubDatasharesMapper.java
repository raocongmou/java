package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.PubDatashares;
import org.dromara.system.domain.vo.PubDatasharesVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 数据共享Mapper接口
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Mapper
public interface PubDatasharesMapper extends BaseMapperPlus<PubDatashares, PubDatasharesVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubDatasharess
     * @return
    */
    boolean saveBatchCom(List<PubDatashares> PubDatasharess);

    Page<PubDatasharesVo> selectVoPageEx(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<PubDatashares> lqw);
}
