package org.dromara.system.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.TsJxhw;
import org.dromara.system.domain.bo.DeclarationMatchListBo;
import org.dromara.system.domain.dto.QueryId;
import org.dromara.system.domain.vo.TsJxhwVo;

import java.util.List;

/**
 * ts_jxhwMapper接口
 *
 * @author xy
 * @date 2025-05-12
 */
@Mapper
public interface TsJxhwMapper extends BaseMapperPlus<TsJxhw, TsJxhwVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param TsJxhws
     * @return
     */
    boolean saveBatchCom(List<TsJxhw> TsJxhws);

    Page<QueryId> queryDeclarationMatchList(@Param("page")Page<QueryId>  page, @Param("bo") DeclarationMatchListBo bo);
}
