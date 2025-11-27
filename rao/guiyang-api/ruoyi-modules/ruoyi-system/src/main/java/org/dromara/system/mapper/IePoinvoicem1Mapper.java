package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IePoinvoicem1;
import org.dromara.system.domain.vo.IePoinvoicem1Vo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 采购发票商品表Mapper接口
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Mapper
public interface IePoinvoicem1Mapper extends BaseMapperPlus<IePoinvoicem1, IePoinvoicem1Vo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePoinvoicem1s
     * @return
    */
    boolean saveBatchCom(List<IePoinvoicem1> IePoinvoicem1s);
    List<IePoinvoicem1Vo> selectVoListWithName(@Param(Constants.WRAPPER) LambdaQueryWrapper<IePoinvoicem1> lqw);
}
