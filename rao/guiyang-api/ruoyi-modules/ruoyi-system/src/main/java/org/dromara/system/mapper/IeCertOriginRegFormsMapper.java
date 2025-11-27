package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeCertOriginRegForms;
import org.dromara.system.domain.vo.IeCertOriginRegFormsVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 产地登记Mapper接口
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Mapper
public interface IeCertOriginRegFormsMapper extends BaseMapperPlus<IeCertOriginRegForms, IeCertOriginRegFormsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeCertOriginRegFormss
     * @return
    */
    boolean saveBatchCom(List<IeCertOriginRegForms> IeCertOriginRegFormss);

    Page<IeCertOriginRegFormsVo> selectPageVo(Page<Object> build, @Param("ew") LambdaQueryWrapper<IeCertOriginRegForms> lqw);

    IeCertOriginRegFormsVo queryById(Long pkid);

    List<IeCertOriginRegFormsVo> selectExcelList(@Param("ew") LambdaQueryWrapper<IeCertOriginRegForms> lqw);
}
