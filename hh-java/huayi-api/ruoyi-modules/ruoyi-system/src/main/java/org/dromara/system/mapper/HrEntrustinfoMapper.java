package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HrEntrustinfo;
import org.dromara.system.domain.vo.HrEntrustinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 合作方基本信息Mapper接口
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Mapper
public interface HrEntrustinfoMapper extends BaseMapperPlus<HrEntrustinfo, HrEntrustinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HrEntrustinfos
     * @return
    */
    boolean saveBatchCom(List<HrEntrustinfo> HrEntrustinfos);
}
