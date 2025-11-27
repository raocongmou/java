package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywProtocolloc;
import org.dromara.system.domain.HhywWarehouseloc;
import org.dromara.system.domain.vo.HhywProtocollocVo;
import org.dromara.system.domain.vo.HhywWarehouselocVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 仓库主Mapper接口
 *
 * @author Xsx
 * @date 2025-09-02
 */
@Mapper
public interface HhywWarehouselocMapper extends BaseMapperPlus<HhywWarehouseloc, HhywWarehouselocVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param HhywWarehouselocs
     * @return
    */
    boolean saveBatchCom(List<HhywWarehouseloc> HhywWarehouselocs);

    HhywWarehouselocVo selectDetail(Long pkid);

    Page<HhywWarehouselocVo> selectPageVo(Page<Object> build, @Param("ew") LambdaQueryWrapper<HhywProtocolloc> lqw);
}
