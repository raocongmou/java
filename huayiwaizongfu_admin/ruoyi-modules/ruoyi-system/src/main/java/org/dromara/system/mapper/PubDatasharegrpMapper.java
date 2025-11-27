package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.PubDatasharegrp;
import org.dromara.system.domain.vo.PubDatasharegrpVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 共享组Mapper接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Mapper
public interface PubDatasharegrpMapper extends BaseMapperPlus<PubDatasharegrp, PubDatasharegrpVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param PubDatasharegrps
     * @return
    */
    boolean saveBatchCom(List<PubDatasharegrp> PubDatasharegrps);

    Page<PubDatasharegrpVo> selectVoPageEx(@Param("page") Page<Object> build,@Param(Constants.WRAPPER) LambdaQueryWrapper<PubDatasharegrp> lqw);
}
