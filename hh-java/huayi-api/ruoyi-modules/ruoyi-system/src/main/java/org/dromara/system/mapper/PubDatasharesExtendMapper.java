package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.PubDatasharesExtend;
import org.dromara.system.domain.vo.PubDatasharesExtendVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 数据共享权限Mapper接口
 *
 * @author Xsx
 * @date 2025-06-25
 */
@Mapper
public interface PubDatasharesExtendMapper extends BaseMapperPlus<PubDatasharesExtend, PubDatasharesExtendVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubDatasharesExtends
     * @return
    */
    boolean saveBatchCom(List<PubDatasharesExtend> PubDatasharesExtends);
}
