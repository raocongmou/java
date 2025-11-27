package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInsurCoT;
import org.dromara.system.domain.vo.IeInsurCoTVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 保险公司Mapper接口
 *
 * @author skype
 * @date 2025-02-17
 */
@Mapper
public interface IeInsurCoTMapper extends BaseMapperPlus<IeInsurCoT, IeInsurCoTVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInsurCoTs
     * @return
    */
    boolean saveBatchCom(List<IeInsurCoT> IeInsurCoTs);
}
