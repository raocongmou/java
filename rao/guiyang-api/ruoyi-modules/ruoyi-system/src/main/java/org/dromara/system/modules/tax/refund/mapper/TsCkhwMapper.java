package org.dromara.system.modules.tax.refund.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.modules.tax.refund.domain.dto.TsCkhw;
import org.dromara.system.modules.tax.refund.domain.bo.DeclarationMatchListBo;
import org.dromara.system.modules.tax.refund.domain.dto.QueryId;
import org.dromara.system.modules.tax.refund.domain.vo.TsCkhwVo;

import java.util.List;

/**
 * ckhwMapper接口
 *
 * @author xy
 * @date 2025-05-12
 */
@Mapper
@DS("kingbase")
public interface TsCkhwMapper extends BaseMapperPlus<TsCkhw, TsCkhwVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param TsCkhws
     * @return
     */
    boolean saveBatchCom(List<TsCkhw> TsCkhws);

    Page<QueryId> queryDeclarationMatchList(@Param("page")Page<QueryId>  page, @Param("bo") DeclarationMatchListBo bo);

    List<TsCkhw> selectBatchByIds(List<Integer> ids);
}
