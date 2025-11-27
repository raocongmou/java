package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeTable3x;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.vo.IeTable3xVo;

import java.util.List;

/**
 * SQLservice数据字典Mapper接口
 *
 * @author Xsx
 * @date 2025-01-06
 */
@DS("sqlserverdb")
@Mapper
public interface IeTable3xMapper extends BaseMapperPlus<IeTable3x, IeTable3xVo> {


    default List<IeTable3xVo> selectDictDataByType(String dictType) {
        return selectVoList(
            new LambdaQueryWrapper<IeTable3x>()
                .eq(IeTable3x::getRefObj, dictType)
                .orderByAsc(IeTable3x::getRefID));
    }

}
