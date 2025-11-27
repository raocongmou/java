package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeProtocolloc;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.vo.IeProtocollocVo;

import java.util.List;

/**
 * 出口协议Mapper接口
 *
 * @author renke
 * @date 2025-01-25
 */
@Mapper
public interface IeProtocollocMapper extends BaseMapperPlus<IeProtocolloc, IeProtocollocVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeProtocollocs
     * @return
    */
    boolean saveBatchCom(List<IeProtocolloc> IeProtocollocs);

    Integer add(IeProtocolloc add);

    /**
     * 根据empId/employeeID获取name
     */
    List<VEmp> getNameById(List<Long> ids);

    /**
     * 分页查询出口协议
     */
    Page<IeProtocollocVo> selectPageVo(Page<IeProtocollocVo> page, @Param("ew") LambdaQueryWrapper<IeProtocolloc> lqw);

    /**
     * 分页查询出口协议（结算员）
     */
    Page<IeProtocollocVo> selectPageVoS(Page<IeProtocollocVo> page, @Param("ew") LambdaQueryWrapper<IeProtocolloc> lqw, Long jobDutyId);

    List<IeProtocollocVo> selectExcelList(@Param("ew") LambdaQueryWrapper<IeProtocolloc> lqw);

    IeProtocollocVo queryById(Long protocolID);
}
