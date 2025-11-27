package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeFinancManagementm;
import org.dromara.system.domain.vo.IeFinancManagementmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 还款明细Mapper接口
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Mapper
public interface IeFinancManagementmMapper extends BaseMapperPlus<IeFinancManagementm, IeFinancManagementmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeFinancManagementms
     * @return
    */
    boolean saveBatchCom(List<IeFinancManagementm> IeFinancManagementms);
}
