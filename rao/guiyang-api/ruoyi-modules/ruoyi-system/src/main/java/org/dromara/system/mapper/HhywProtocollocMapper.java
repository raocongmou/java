package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywProtocolloc;
import org.dromara.system.domain.vo.HhywProtocollocVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 协议相关信息存储Mapper接口
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Mapper
public interface HhywProtocollocMapper extends BaseMapperPlus<HhywProtocolloc, HhywProtocollocVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywProtocollocs
     * @return
    */
    boolean saveBatchCom(List<HhywProtocolloc> HhywProtocollocs);

    HhywProtocollocVo selectDetail(Long pkid);

    Page<HhywProtocollocVo> selectPageVo(Page<Object> build, @Param("ew") Wrapper<HhywProtocolloc> wrapper);

    HhywProtocollocVo getCoNameJc(@Param(Constants.WRAPPER) Wrapper<HhywProtocolloc> lqw);
}
