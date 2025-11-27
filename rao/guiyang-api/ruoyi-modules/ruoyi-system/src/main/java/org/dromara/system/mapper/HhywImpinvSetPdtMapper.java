package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.HhywImpinvSetPdt;
import org.dromara.system.domain.vo.HhywImpinvSetPdtVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 结算单进口商品表Mapper接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Mapper

public interface HhywImpinvSetPdtMapper extends BaseMapperPlus<HhywImpinvSetPdt, HhywImpinvSetPdtVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpinvSetPdts
     * @return
    */
    boolean saveBatchCom(List<HhywImpinvSetPdt> HhywImpinvSetPdts);


    List<HhywImpinvSetPdt> selectListEx(LambdaQueryWrapper<HhywImpinvSetPdt> in);
}
