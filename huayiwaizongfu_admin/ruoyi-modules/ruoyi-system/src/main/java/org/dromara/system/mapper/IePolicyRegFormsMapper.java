package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IePolicyRegForms;
import org.dromara.system.domain.vo.IePolicyRegFormsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 保单登记Mapper接口
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Mapper
public interface IePolicyRegFormsMapper extends BaseMapperPlus<IePolicyRegForms, IePolicyRegFormsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IePolicyRegFormss
     * @return
    */
    boolean saveBatchCom(List<IePolicyRegForms> IePolicyRegFormss);

    /**
     * 分页查询保单登记
     */
    Page<IePolicyRegFormsVo> selectPageVo(Page<IePolicyRegFormsVo> build, @Param("ew") LambdaQueryWrapper<IePolicyRegForms> lqw);

    List<IePolicyRegFormsVo> selectExcelList(@Param("ew") LambdaQueryWrapper<IePolicyRegForms> lqw);

    IePolicyRegFormsVo queryById(Long pkid);
}
