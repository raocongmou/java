package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeForwardsets;
import org.dromara.system.domain.vo.IeForwardsetsVo;

import java.util.List;

/**
 * 远期结汇Mapper接口
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Mapper
public interface IeForwardsetsMapper extends BaseMapperPlus<IeForwardsets, IeForwardsetsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeForwardsetss
     * @return
    */
    boolean saveBatchCom(List<IeForwardsets> IeForwardsetss);


    Page<IeForwardsetsVo> queryPageList(@Param(Constants.WRAPPER) Wrapper<IeForwardsets> queryWrapper, Page<IeForwardsets> page);


    IeForwardsetsVo selectVoByPkid(Long pkid);

    int insertVo(IeForwardsets ieForwardsets);
}
