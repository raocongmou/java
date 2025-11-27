package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeFilesupload;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 通用单据附件Mapper接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Mapper
public interface IeFilesuploadMapper extends BaseMapperPlus<IeFilesupload, IeFilesuploadVo> {

    List<IeFilesuploadVo> selectVoListEx(@Param(Constants.WRAPPER) Wrapper<IeFilesupload> lqw);
}
