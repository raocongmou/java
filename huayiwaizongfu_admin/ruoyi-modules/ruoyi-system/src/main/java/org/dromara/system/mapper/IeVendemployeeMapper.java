package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeVendemployee;
import org.dromara.system.domain.vo.IeVendemployeeVo;

import java.util.List;

/**
 * 国内公司业务员Mapper接口
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Mapper
public interface IeVendemployeeMapper extends BaseMapperPlus<IeVendemployee, IeVendemployeeVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendemployees
     * @return
    */
    boolean saveBatchCom(List<IeVendemployee> IeVendemployees);


    List<IeVendemployeeVo> selectIeVendemployeeVoList(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeVendemployee> lqw);

    void deleteByVendorno(String vendorno);
}
