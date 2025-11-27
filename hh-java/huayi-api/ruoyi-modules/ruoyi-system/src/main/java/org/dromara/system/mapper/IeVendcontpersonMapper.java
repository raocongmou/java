package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendcontperson;
import org.dromara.system.domain.vo.IeVendcontpersonVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内公司联系人Mapper接口
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Mapper
public interface IeVendcontpersonMapper extends BaseMapperPlus<IeVendcontperson, IeVendcontpersonVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendcontpersons
     * @return
    */
    boolean saveBatchCom(List<IeVendcontperson> IeVendcontpersons);

    boolean updateBatch(List<IeVendcontperson> ieVendcontpersons);
}
