package org.dromara.resource.api;

import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.resource.api.domain.RemoteFile;
import org.dromara.x.file.storage.core.FileInfo;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 文件服务
 *
 * @author Lion Li
 */
public interface RemoteFileService {

    /**
     * 上传文件
     *
     * @param file 文件信息
     * @return 结果
     */
//    RemoteFile upload(String name, String originalFilename, String contentType, byte[] file) throws ServiceException;

    RemoteFile upload(String name, String originalFilename, String contentType, byte[] file, String path) throws ServiceException;

    /**
     * 通过ossId查询对应的url
     *
     * @param ossIds ossId串逗号分隔
     * @return url串逗号分隔
     */
    String selectUrlByIds(String ossIds);

    /**
     * 通过ossId查询列表
     *
     * @param ossIds ossId串逗号分隔
     * @return 列表
     */
    List<RemoteFile> selectByIds(String ossIds);


    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 文件下载方法，支持一次性下载完整文件
     *
     * @param ossId OSS对象ID
     * @return
     */
    File download(Long ossId) throws IOException;

    void download(Long ossId, HttpServletResponse response) throws IOException;

    FileInfo downloadbyossId(Long ossId) throws IOException;

    void deleteFileDetails(List<String> fileurl);

    HashMap<String, Object> copyfile(String fileurl);
}
