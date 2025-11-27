package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeExpressRegForms;
import org.dromara.system.domain.vo.IeExpressRegFormsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 国际快递登记Mapper接口
 *
 * @author Xsx
 * @date 2025-02-03
 */
@Mapper
public interface IeExpressRegFormsMapper extends BaseMapperPlus<IeExpressRegForms, IeExpressRegFormsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeExpressRegFormss
     * @return
    */
    boolean saveBatchCom(List<IeExpressRegForms> IeExpressRegFormss);

    IeExpressRegFormsVo selectVoByIdEx(@Param("pkid") Long pkid);

    Page<IeExpressRegFormsVo> selectVoPageEx(@Param("page") Page<IeExpressRegForms> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeExpressRegForms> lqw,@Param("whereOr") String whereOr);

    List<IeExpressRegFormsVo> selectExcelList(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeExpressRegForms> lqw);
}
