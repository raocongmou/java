package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywCriditletter;
import org.dromara.system.domain.vo.HhywCriditletterVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.Date;
import java.util.List;

/**
 * 信用证资料Mapper接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Mapper

public interface HhywCriditletterMapper extends BaseMapperPlus<HhywCriditletter, HhywCriditletterVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywCriditletters
     * @return
    */
    boolean saveBatchCom(List<HhywCriditletter> HhywCriditletters);

    Date selectCriditdateByImpordersid(Long impordersid);

    HhywCriditletterVo selectFirstCriditByImpordersid(@Param("impordersid") Long impordersid);
}
