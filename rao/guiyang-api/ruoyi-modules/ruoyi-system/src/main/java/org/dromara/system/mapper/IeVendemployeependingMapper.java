package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeVendemployeepending;
import org.dromara.system.domain.vo.IeVendemployeependingVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品准入合作方信息Mapper接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Mapper
public interface IeVendemployeependingMapper extends BaseMapperPlus<IeVendemployeepending, IeVendemployeependingVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendemployeependings
     * @return
    */
    boolean saveBatchCom(List<IeVendemployeepending> IeVendemployeependings);

    List<IeVendemployeependingVo> queryListEx(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeVendemployeepending> lqw);
}
