package org.dromara.resource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.dromara.resource.domain.FileDetail;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.resource.domain.vo.FileDetailVo;

import java.util.List;

/**
 * 文件记录Mapper接口
 *
 * @author Xsx
 * @date 2025-07-07
 */
@Mapper
public interface FileDetailMapper extends BaseMapper<FileDetail> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param FileDetails
     * @return
    */
    boolean saveBatchCom(List<FileDetail> FileDetails);
}
