package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeBanknumbers;
import org.dromara.system.domain.vo.IeBanknumbersVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 开户行Mapper接口
 *
 * @author Xsx
 * @date 2025-02-28
 */
@Mapper
public interface IeBanknumbersMapper extends BaseMapperPlus<IeBanknumbers, IeBanknumbersVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeBanknumberss
     * @return
    */
    boolean saveBatchCom(List<IeBanknumbers> IeBanknumberss);
}
