package org.dromara.system.service;

import org.dromara.system.domain.IeDocFiles;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.bo.IeFilesuploadBo;

import java.util.List;

/**
* @author XSX
* @description 针对表【ie_doc_files】的数据库操作Service
* @createDate 2025-01-08 16:23:27
*/
public interface IeDocFilesService extends IService<IeDocFiles> {

    String getCono();

    List<IeDocFiles> getlist(IeFilesuploadBo bo);
}
