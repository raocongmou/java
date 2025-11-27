package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInsurcocontactt;
import org.dromara.system.domain.vo.IeInsurcocontacttVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 保险公司联系人Mapper接口
 *
 * @author skype
 * @date 2025-03-11
 */
@Mapper
public interface IeInsurcocontacttMapper extends BaseMapperPlus<IeInsurcocontactt, IeInsurcocontacttVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInsurcocontactts
     * @return
    */
    boolean saveBatchCom(List<IeInsurcocontactt> IeInsurcocontactts);
}
