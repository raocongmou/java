package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.SysCusHsCodeItems;
import org.dromara.system.domain.vo.SysCusHsCodeItemsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 海关编码申报要素Mapper接口
 *
 * @author Xsx
 * @date 2025-02-12
 */
@Mapper
public interface SysCusHsCodeItemsMapper extends BaseMapperPlus<SysCusHsCodeItems, SysCusHsCodeItemsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param SysCusHsCodeItemss
     * @return
    */
    boolean saveBatchCom(List<SysCusHsCodeItems> SysCusHsCodeItemss);
}
