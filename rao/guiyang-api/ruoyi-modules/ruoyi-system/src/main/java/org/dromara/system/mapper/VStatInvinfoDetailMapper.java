package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.VStatInvinfoDetail;
import org.dromara.system.domain.vo.VStatInvinfoDetailVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 报表出口单证明细Mapper接口
 *
 * @author Xsx
 * @date 2025-07-30
 */
@Mapper
public interface VStatInvinfoDetailMapper extends BaseMapperPlus<VStatInvinfoDetail, VStatInvinfoDetailVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param VStatInvinfoDetails
     * @return
    */
    boolean saveBatchCom(List<VStatInvinfoDetail> VStatInvinfoDetails);

    Page<VStatInvinfoDetailVo> queryPageDetailList(@Param("page") Page<Object> build,@Param("whereOr") String whereOr, @Param(Constants.WRAPPER) LambdaQueryWrapper<VStatInvinfoDetail> lqw);
}
