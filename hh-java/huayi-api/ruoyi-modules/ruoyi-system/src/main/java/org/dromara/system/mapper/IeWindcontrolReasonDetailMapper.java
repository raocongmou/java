package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeWindcontrolReasonDetail;
import org.dromara.system.domain.vo.IeWindcontrolReasonDetailVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 风控事由明细Mapper接口
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Mapper
public interface IeWindcontrolReasonDetailMapper extends BaseMapperPlus<IeWindcontrolReasonDetail, IeWindcontrolReasonDetailVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeWindcontrolReasonDetails
     * @return
    */
    boolean saveBatchCom(List<IeWindcontrolReasonDetail> IeWindcontrolReasonDetails);
}
