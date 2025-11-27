package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeCrmProductinfo;
import org.dromara.system.domain.vo.IeCrmProductinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 客户商品Mapper接口
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Mapper
public interface IeCrmProductinfoMapper extends BaseMapperPlus<IeCrmProductinfo, IeCrmProductinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeCrmProductinfos
     * @return
    */
    boolean saveBatchCom(List<IeCrmProductinfo> IeCrmProductinfos);

    Page<IeCrmProductinfoVo> queryPageListByEmpno(@Param("empno") String empno, @Param("page") Page<Object> build, @Param(Constants.WRAPPER) LambdaQueryWrapper<IeCrmProductinfo> lqw);
}
