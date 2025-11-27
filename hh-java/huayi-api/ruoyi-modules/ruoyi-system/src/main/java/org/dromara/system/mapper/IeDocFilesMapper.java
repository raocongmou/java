package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeDocFiles;

/**
 * @author XSX
 * @description 针对表【ie_doc_files】的数据库操作Mapper
 * @createDate 2025-01-08 16:23:27
 * @Entity org.dromara.system.domain.IeDocFiles
 */
@Mapper
@DS("sqlserverdb")
public interface IeDocFilesMapper extends BaseMapper<IeDocFiles> {

    String getCono();

    IeDocFiles selectBakFileById(@Param("pkId") Long pkId);

    IeDocFiles selectPayNingBoRecFile(@Param("payNo") String payNo);

    IeDocFiles selectPayCbsRecFile(@Param("payNo") String payNo);
}




