package org.dromara.resource.dubbo;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.file.FileNameUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.oss.core.OssClient;
import org.dromara.common.oss.factory.OssFactory;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.resource.api.domain.RemoteFile;
import org.dromara.resource.domain.bo.SysOssBo;
import org.dromara.resource.domain.vo.SysOssVo;
import org.dromara.resource.service.ISysOssService;
import org.dromara.resource.service.impl.FileDetailServiceImpl;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.upload.UploadPretreatment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 文件请求处理
 *
 * @author Lion Li
 */
@Slf4j
@Service
@RequiredArgsConstructor
@DubboService
public class RemoteFileServiceImpl implements RemoteFileService {

    private final ISysOssService sysOssService;

    @Autowired
    private FileStorageService fileStorageService;//注入实列

    @Autowired
    private FileDetailServiceImpl fileDetailService;

    /**
     * 文件上传请求
     */
    @Transactional(rollbackFor = Exception.class,propagation = Propagation.REQUIRES_NEW)
    @Override
    public RemoteFile upload(String name, String originalFilename, String contentType, byte[] file, String path) throws ServiceException {
        try {
            String suffix = StringUtils.substring(originalFilename, originalFilename.lastIndexOf("."), originalFilename.length());
//            OssClient storage = OssFactory.instance();
//            UploadResult uploadResult = storage.uploadSuffix(file, suffix);
            String format = DateUtil.format(new Date(), "yyyy-MM-dd");
            //这里上传的时候，如果已经创建了实现FileRecorder接口的类，这里会自动写数据库
            UploadPretreatment uppre = fileStorageService.of(file).setOriginalFilename(originalFilename);


            if (StrUtil.isNotBlank(path)){
                uppre.setPath(path+"/");
            }else {
                uppre.setPath(format+"/");
            }
            FileInfo uploadResult = uppre.upload();


            // 保存文件信息
            SysOssBo oss = new SysOssBo();
            oss.setUrl(uploadResult.getUrl());
            oss.setFileSuffix(suffix);
            oss.setFileName(uploadResult.getPath()+"/"+uploadResult.getFilename());
            oss.setOriginalName(originalFilename);
            oss.setService("ftpserver");
            sysOssService.insertByBo(oss);
            RemoteFile sysFile = new RemoteFile();
            sysFile.setOssId(oss.getOssId());
            sysFile.setName(uploadResult.getFilename());
            sysFile.setUrl(uploadResult.getUrl());
            sysFile.setOriginalName(originalFilename);
            sysFile.setFileSuffix(suffix);
            return sysFile;
        } catch (Exception e) {
            log.error("上传文件失败", e);
//            throw new ServiceException("上传文件失败");
            throw e;
        }

    }

    /**
     * 通过ossId查询对应的url
     *
     * @param ossIds ossId串逗号分隔
     * @return url串逗号分隔
     */
    @Override
    public String selectUrlByIds(String ossIds) {
        return sysOssService.selectUrlByIds(ossIds);
    }

    /**
     * 通过ossId查询列表
     *
     * @param ossIds ossId串逗号分隔
     * @return 列表
     */
    @Override
    public List<RemoteFile> selectByIds(String ossIds){
        List<SysOssVo> sysOssVos = sysOssService.listByIds(StringUtils.splitTo(ossIds, Convert::toLong));
        return MapstructUtils.convert(sysOssVos, RemoteFile.class);
    }

    /**
     * 删除文件
     * @return
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid){

        return sysOssService.deleteWithValidByIds(ids, isValid);
    }

    @Override
    public File download(Long ossId) throws IOException {
        System.out.println("ossId:"+ossId);
        SysOssVo sysossvo = sysOssService.getById(ossId);
        OssClient storage = OssFactory.instance(sysossvo.getService());


        Path a = storage.fileDownload(sysossvo.getFileName());
        return a.toFile();
    }

    /**
     * 隔离下载
     * @param ossId
     * @param response
     * @throws IOException
     */
    @Override
    public void download(Long ossId, HttpServletResponse response) throws IOException {
        sysOssService.download(ossId, response);
    }


    /**
     * 隔离下载
     *
     * @param ossId
     * @return
     * @throws IOException
     */
    @Override
    public FileInfo downloadbyossId(Long ossId) throws IOException {
        return sysOssService.downloadbyossId(ossId);
    }

    @Override
    public void deleteFileDetails(List<String> fileurl) {
        for (String url : fileurl){
            fileStorageService.delete(url);
        }

    }


    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public HashMap<String, Object> copyfile(String fileurl) {
        FileInfo fileInfoByUrl = fileStorageService.getFileInfoByUrl(fileurl);
        String format = DateUtil.format(new Date(), "yyyy-MM-dd");
        FileInfo copy1 = fileStorageService.copy(fileInfoByUrl).setFilename(IdUtil.simpleUUID()+"."+ FileNameUtil.extName(fileInfoByUrl.getFilename())).setPath(format + "/").copy();
        HashMap<String, Object> res = new HashMap<>();
//        res.put("docentry", copy1.getUrl());
        res.put("ossid", copy1.getId());
        res.put("fileurl", copy1.getUrl());
        return res;
    }

}
