package org.dromara.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.system.domain.vo.HhywRecpayregistmVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 收款登记明细Mapper接口
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Mapper

public interface HhywRecpayregistmMapper extends BaseMapperPlus<HhywRecpayregistm, HhywRecpayregistmVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywRecpayregistms
     * @return
    */
    boolean saveBatchCom(List<HhywRecpayregistm> HhywRecpayregistms);
    List<HhywRecpayregistmVo> selectFullDetailsByRanos(@Param("ranos") List<String> ranos);
   // @MapKey( "orderno")
    List<Map<String, Object>> selectContractByOrderno(@Param("orderno") String orderno);

    Map<String, Object> selectContractWithNamesByOrderno(@Param("orderno") String orderno);
    List<Map<String, Object>> selectContractWithNamesByOrdernos(@Param("list") Collection<String> ordernos);


    List<HhywRecpayregistm> selectListByRano(@Param("rano") String rano);
}
