package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpcontractm;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 商品明细Mapper接口
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Mapper
public interface HhywImpcontractmMapper extends BaseMapperPlus<HhywImpcontractm, HhywImpcontractmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywImpcontractms
     * @return
    */
    boolean saveBatchCom(List<HhywImpcontractm> HhywImpcontractms);

    HhywImpcontractmVo selectDetail(@Param("ordermid") Long ordermid);

    Page<HhywImpcontractmVo> getDetailByImpordersid(
        Page<?> page,
        @Param("impordersid") Long impordersid
    );

    List<HhywImpcontractm> selectByOrdermidAndPdtidList(@Param("ordermid") Long ordermid, @Param("pdtidList") List<String> pdtidList);

    HhywImpcontractm selectByOrdermidAndPdtid(@Param("ordermid") Long ordermid, @Param("pdtid") Long pdtid);

}
