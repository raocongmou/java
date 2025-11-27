package org.dromara.resource.api;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.resource.api.domain.RemoteFile;
import org.dromara.x.file.storage.core.FileInfo;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 文件服务(降级处理)
 *
 * @author Lion Li
 */
@Slf4j
public class RemoteFileServiceMock implements RemoteFileService {

    /**
     * 上传文件
     *
     * @param file 文件信息
     * @return 结果
     */

    @Override
    public RemoteFile upload(String name, String originalFilename, String contentType, byte[] file, String path) throws ServiceException {
        log.warn("服务调用异常 -> 降级处理");
        return null;
    }

    /**
     * 通过ossId查询对应的url
     *
     * @param ossIds ossId串逗号分隔
     * @return url串逗号分隔
     */
    @Override
    public String selectUrlByIds(String ossIds) {
        log.warn("服务调用异常 -> 降级处理");
        return StringUtils.EMPTY;
    }

    /**
     * 通过ossId查询列表
     *
     * @param ossIds ossId串逗号分隔
     * @return 列表
     */
    @Override
    public List<RemoteFile> selectByIds(String ossIds) {
        log.warn("服务调用异常 -> 降级处理");
        return List.of();
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        log.warn("服务调用异常 -> 降级处理");
        return null;
    }

    @Override
    public File download(Long ossId) throws IOException {

        return null;
    }

    @Override
    public void download(Long ossId, HttpServletResponse response) throws IOException {

    }

    @Override
    public FileInfo downloadbyossId(Long ossId) throws IOException {
        return null;
    }

    @Override
    public void deleteFileDetails(List<String> fileurl) {

    }

    @Override
    public HashMap<String, Object> copyfile(String fileurl) {
        return null;
    }

}
