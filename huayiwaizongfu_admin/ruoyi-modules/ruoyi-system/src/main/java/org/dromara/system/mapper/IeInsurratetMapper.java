package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeInsurratet;
import org.dromara.system.domain.vo.IeInsurratetVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 保险公司保险费率Mapper接口
 *
 * @author skype
 * @date 2025-03-10
 */
@Mapper
public interface IeInsurratetMapper extends BaseMapperPlus<IeInsurratet, IeInsurratetVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeInsurratets
     * @return
    */
    boolean saveBatchCom(List<IeInsurratet> IeInsurratets);
}
