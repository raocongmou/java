package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeFilesupload;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

/**
 * 通用单据附件Mapper接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Mapper
public interface IeFilesuploadMapper extends BaseMapperPlus<IeFilesupload, IeFilesuploadVo> {

}
