package org.dromara.system.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywEmpcontractm;
import org.dromara.system.domain.vo.HhywEmpcontractmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.HhywImpcontractmVo;

import java.util.List;

/**
 * 进口订单受理商品明细Mapper接口
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Mapper
public interface HhywEmpcontractmMapper extends BaseMapperPlus<HhywEmpcontractm, HhywEmpcontractmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywEmpcontractms
     * @return
    */
    boolean saveBatchCom(List<HhywEmpcontractm> HhywEmpcontractms);

    List<HhywEmpcontractmVo> getDetailByImpordersid(@Param("empordersid") Long empordersid);
}
