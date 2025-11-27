package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IePoproductm;
import org.dromara.system.domain.vo.IePoproductmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 国内采购合同-商品清单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Mapper
public interface IePoproductmMapper extends BaseMapperPlus<IePoproductm, IePoproductmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePoproductms
     * @return
    */
    boolean saveBatchCom(List<IePoproductm> IePoproductms);
}
