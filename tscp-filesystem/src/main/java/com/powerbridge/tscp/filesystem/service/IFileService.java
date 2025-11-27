package com.powerbridge.tscp.filesystem.service;

import com.powerbridge.tscp.filesystem.dto.FileModel;
import com.powerbridge.tscp.filesystem.exception.BussinessException;

import javax.servlet.http.HttpServletResponse;

/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:01
 * @remark
 **/
public interface IFileService {
    /**
     * 保存一个上传的文件
     *
     * @param fileBean
     * @return
     */
    FileModel storeFile(FileModel fileBean) throws BussinessException;

    FileModel loadFileAsResource(FileModel fileModel) throws BussinessException;

    void downloadFile(String fileId, HttpServletResponse response) throws BussinessException;

}

