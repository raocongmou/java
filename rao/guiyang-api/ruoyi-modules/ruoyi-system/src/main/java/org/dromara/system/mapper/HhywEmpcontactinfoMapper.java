package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywEmpcontactinfo;
import org.dromara.system.domain.vo.HhywEmpcontactinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 联系信息Mapper接口
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Mapper
public interface HhywEmpcontactinfoMapper extends BaseMapperPlus<HhywEmpcontactinfo, HhywEmpcontactinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywEmpcontactinfos
     * @return
    */
    boolean saveBatchCom(List<HhywEmpcontactinfo> HhywEmpcontactinfos);

    List<HhywEmpcontactinfoVo> getDetailByImpordersid(@Param("empordersid") Long empordersid);
}
