package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeBanks;
import org.dromara.system.domain.vo.IeBanksVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 多账户Mapper接口
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Mapper
public interface IeBanksMapper extends BaseMapperPlus<IeBanks, IeBanksVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeBankss
     * @return
    */
    boolean saveBatchCom(List<IeBanks> IeBankss);
}
