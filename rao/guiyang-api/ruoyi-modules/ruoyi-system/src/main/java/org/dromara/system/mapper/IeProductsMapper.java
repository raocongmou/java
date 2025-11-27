package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeProducts;
import org.dromara.system.domain.bo.IeProductsBo;
import org.dromara.system.domain.vo.IeProductsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 商品库Mapper接口
 *
 * @author Xsx
 * @date 2025-08-13
 */
@Mapper
public interface IeProductsMapper extends BaseMapperPlus<IeProducts, IeProductsVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param IeProductss
     * @return
     */
    boolean saveBatchCom(List<IeProducts> IeProductss);

    //  String selectMaxPdtno1ByPdtcode(@Param("prefix") String prefix);
    default String selectMaxPdtno1ByPdtcode(String hsPrefix) {
        LambdaQueryWrapper<IeProducts> queryWrapper = Wrappers.lambdaQuery(IeProducts.class)
            .select(IeProducts::getPdtNo1)
            .likeRight(IeProducts::getPdtNo1, hsPrefix)
            .eq(IeProducts::getUseFlag, "N")
            .orderByDesc(IeProducts::getPdtNo1)
            .last("LIMIT 1");

        IeProducts result = this.selectOne(queryWrapper);
        return result != null ? result.getPdtNo1() : null;
    }


//    Page<IeProductsVo> selectVoPageEx(@Param("page")Page<Object> build, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeProducts> lqw);

    Page<IeProductsVo> selectVoPageEx(@Param("page") Page<Object> build,
                                      @Param("ew") LambdaQueryWrapper<IeProducts> lqw);

    Integer selectMaxSeqByHsPrefix(@Param("hsPrefix") String hsPrefix);

    IeProductsVo selectVoWithTaxRateById(@Param("pdtId") Long pdtId);

}
