package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeWindcontrolPdt;
import org.dromara.system.domain.vo.IeWindcontrolPdtVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 风控商品大类Mapper接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Mapper
public interface IeWindcontrolPdtMapper extends BaseMapperPlus<IeWindcontrolPdt, IeWindcontrolPdtVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeWindcontrolPdts
     * @return
    */
    boolean saveBatchCom(List<IeWindcontrolPdt> IeWindcontrolPdts);
}
