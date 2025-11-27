package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeSysRiskBasedata;
import org.dromara.system.domain.vo.IeSysRiskBasedataVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 风险表Mapper接口
 *
 * @author Xsx
 * @date 2025-03-14
 */
@Mapper
public interface IeSysRiskBasedataMapper extends BaseMapperPlus<IeSysRiskBasedata, IeSysRiskBasedataVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeSysRiskBasedatas
     * @return
    */
    boolean saveBatchCom(List<IeSysRiskBasedata> IeSysRiskBasedatas);
}
