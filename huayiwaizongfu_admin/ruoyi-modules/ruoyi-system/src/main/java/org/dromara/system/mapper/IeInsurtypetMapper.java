package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInsurtypet;
import org.dromara.system.domain.vo.IeInsurtypetVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 保险险种管理Mapper接口
 *
 * @author skype
 * @date 2025-03-11
 */
@Mapper
public interface IeInsurtypetMapper extends BaseMapperPlus<IeInsurtypet, IeInsurtypetVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInsurtypets
     * @return
    */
    boolean saveBatchCom(List<IeInsurtypet> IeInsurtypets);
}
