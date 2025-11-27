package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeVendorsManager;
import org.dromara.system.domain.vo.IeVendorsManagerVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 启信宝主要人员Mapper接口
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Mapper
public interface IeVendorsManagerMapper extends BaseMapperPlus<IeVendorsManager, IeVendorsManagerVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeVendorsManagers
     * @return
    */
    boolean saveBatchCom(List<IeVendorsManager> IeVendorsManagers);
}
