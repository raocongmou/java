package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeCustomerpdt;
import org.dromara.system.domain.vo.IeCustomerpdtVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品准入Mapper接口
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Mapper
public interface IeCustomerpdtMapper extends BaseMapperPlus<IeCustomerpdt, IeCustomerpdtVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeCustomerpdts
     * @return
    */
    boolean saveBatchCom(List<IeCustomerpdt> IeCustomerpdts);

    Page<IeCustomerpdtVo> selectVoPageEx(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<IeCustomerpdt> lqw);
}
