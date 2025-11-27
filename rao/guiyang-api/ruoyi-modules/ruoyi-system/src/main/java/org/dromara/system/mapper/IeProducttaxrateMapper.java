package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeProducttaxrate;
import org.dromara.system.domain.vo.IeProducttaxrateVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * 商品库税率表Mapper接口
 *
 * @author Xsx
 * @date 2025-08-13
 */
@Mapper
public interface IeProducttaxrateMapper extends BaseMapperPlus<IeProducttaxrate, IeProducttaxrateVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeProducttaxrates
     * @return
    */
    boolean saveBatchCom(List<IeProducttaxrate> IeProducttaxrates);

//根据商品编码查询商品信息
    IeProducttaxrate selectTaxRateByHsCode(@Param("hsCode") String hsCode);

    int insertSelective(IeProducttaxrate finalRate);
}
