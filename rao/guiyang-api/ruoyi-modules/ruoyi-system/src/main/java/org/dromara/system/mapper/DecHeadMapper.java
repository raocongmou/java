package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.DecHead;
import org.dromara.system.domain.bo.DecHeadPageBo;
import org.dromara.system.domain.vo.DecHeadPageVo;
import org.dromara.system.domain.vo.DecHeadVo;

import java.util.HashMap;
import java.util.List;

/**
 * 报关单Mapper接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Mapper
public interface DecHeadMapper extends BaseMapperPlus<DecHead, DecHeadVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param DecHeads
     * @return
     */
    boolean saveBatchCom(List<DecHead> DecHeads);

    List<DecHeadPageVo> selectDecHeadPageList(@Param("qo") DecHeadPageBo qo, @Param("otherWhere") String otherWhere,@Param("page") Page<DecHeadPageVo> page);

    @Select({"exec p_relase_bgd #{param}, 0, 0"})
    void cancel(@Param("param") String param);


    List<HashMap<String,Object>> match(@Param("param") String param);
}
