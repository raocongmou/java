package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpcontactinfo;
import org.dromara.system.domain.vo.HhywImpcontactinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 联系信息明细Mapper接口
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Mapper
public interface HhywImpcontactinfoMapper extends BaseMapperPlus<HhywImpcontactinfo, HhywImpcontactinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpcontactinfos
     * @return
    */
    boolean saveBatchCom(List<HhywImpcontactinfo> HhywImpcontactinfos);

    HhywImpcontactinfoVo selectDetail(@Param("pkid") Long pkid);

    List<HhywImpcontactinfoVo> getDetailByImpordersid(@Param("impordersid") Long impordersid);
}
