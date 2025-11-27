package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.FileDetail;

import java.util.List;

/**
 * 文件记录Mapper接口
 *
 * @author Xsx
 * @date 2025-07-07
 */
@Mapper
public interface FileDetailMapper extends BaseMapper<FileDetail> {

}
