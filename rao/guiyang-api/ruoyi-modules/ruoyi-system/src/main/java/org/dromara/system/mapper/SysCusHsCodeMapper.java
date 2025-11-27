package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.SysCusHsCode;
import org.dromara.system.domain.vo.SysCusHsCodeVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 海关编码Mapper接口
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Mapper
public interface SysCusHsCodeMapper extends BaseMapperPlus<SysCusHsCode, SysCusHsCodeVo> {
//    int existsByHs(@Param("hsPrefix") String hsPrefix);
}
