package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HrWorkexperience;
import org.dromara.system.domain.vo.HrWorkexperienceVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 合作方资料Mapper接口
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Mapper
public interface HrWorkexperienceMapper extends BaseMapperPlus<HrWorkexperience, HrWorkexperienceVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HrWorkexperiences
     * @return
    */
    boolean saveBatchCom(List<HrWorkexperience> HrWorkexperiences);

    List<HrWorkexperienceVo> selectVoListParse(@Param(Constants.WRAPPER) LambdaQueryWrapper<HrWorkexperience> lqw);
}
