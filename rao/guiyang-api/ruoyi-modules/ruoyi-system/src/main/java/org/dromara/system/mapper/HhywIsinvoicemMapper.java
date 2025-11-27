package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywIsinvoicem;
import org.dromara.system.domain.vo.HhywIsinvoicemVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国内销售开票主表Mapper接口
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Mapper

public interface HhywIsinvoicemMapper extends BaseMapperPlus<HhywIsinvoicem, HhywIsinvoicemVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywIsinvoicems
     * @return
    */
    boolean saveBatchCom(List<HhywIsinvoicem> HhywIsinvoicems);
    List<HhywIsinvoicem> selectListByDocentryList(@Param("list") List<Long> docentryList);

}
