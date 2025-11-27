package org.dromara.system.service;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.anyline.util.DateUtil;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.core.utils.file.MimeTypeUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeDocFileHttpEntity;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.dto.FileDownDto;
import org.dromara.system.service.impl.IeDocFileHttpServiceImpl;
import org.dromara.system.service.impl.IeDocFilesServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class ErpIeDocFilesService {

    // private final static String FILE_ROOT_DIR = "/www/wwwroot/huayifileuploads";
     private final static String FILE_ROOT_DIR = "D:\\";

    private final IeDocFilesServiceImpl ieDocFilesServiceImpl;
    private final IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl;

    public ErpIeDocFilesService(IeDocFilesServiceImpl ieDocFilesServiceImpl, IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl) {
        this.ieDocFilesServiceImpl = ieDocFilesServiceImpl;
        this.ieDocFileHttpServiceImpl = ieDocFileHttpServiceImpl;
    }

    /**
     * cs端上传附件
     * @param fileUid
     * @param multipartFile
     * @return
     */
    public String uploadCsClientFile(String fileUid, MultipartFile multipartFile) {
        IeDocFileHttpEntity fileHttpEntity = ieDocFileHttpServiceImpl.selectByUid(fileUid);
        if (Objects.isNull(fileHttpEntity) || fileHttpEntity.getFlag() != 0) {
            return "ERROR error file uid";
        }
        String objectNo = fileHttpEntity.getObjectNo();
        String filePath;
        try {
            filePath = storeErpFile(objectNo, multipartFile);
        } catch (IOException e) {
            throw new ServiceException("保存附件失败");
        }
        if (org.apache.commons.lang3.StringUtils.isNotEmpty(filePath)) {
            fileHttpEntity.setFileName(multipartFile.getOriginalFilename());
            fileHttpEntity.setFilePath(filePath);
            fileHttpEntity.setFileUrl(filePath);
            fileHttpEntity.setFlag(10);
            fileHttpEntity.setFileDate(DateUtil.now());
            ieDocFileHttpServiceImpl.updateById(fileHttpEntity);
            return "SUCCESS";
        }
        fileHttpEntity.setFlag(5);
        fileHttpEntity.setFileDate(DateUtil.now());
        ieDocFileHttpServiceImpl.updateById(fileHttpEntity);
        return "ERROR save file error";
    }

    /**
     * bs 端上传附件
     * @param objectNo 单据类型
     * @param multipartFile
     * @return
     */
    public String uploadFile(String objectNo, MultipartFile multipartFile) {
        String filePath;
        try {
            filePath = storeErpFile(objectNo, multipartFile);
        } catch (IOException e) {
            throw new ServiceException("保存附件失败");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        String username = loginUser.getUsername();
        String uuid = StrUtil.uuid().substring(0, 19);
        IeDocFileHttpEntity ieDocFileHttpEntity = new IeDocFileHttpEntity();
        ieDocFileHttpEntity.setFileName(multipartFile.getOriginalFilename());
        ieDocFileHttpEntity.setFileDate(DateUtils.getNowDate());
        ieDocFileHttpEntity.setFlag(10);
        ieDocFileHttpEntity.setFilePath(filePath);
        ieDocFileHttpEntity.setFileUrl(filePath);
        ieDocFileHttpEntity.setUuid(uuid);
        ieDocFileHttpEntity.setUserNo(username);
        ieDocFileHttpEntity.setObjectNo(objectNo);
        ieDocFileHttpServiceImpl.save(ieDocFileHttpEntity);
        return uuid;
    }

    /**
     * B 端下载附件的时候， 返回文件流
     * @param fileDownDto
     * @return
     */
    public IeDocFileHttpEntity getFileHttpById(FileDownDto fileDownDto) throws IOException {
        Long refFilePkId = fileDownDto.getRefFilePkId();
        //TODO 需要根据  单据类型、单据号、单据id 等信息，判断当前用户是否有权限下载附件。
        IeDocFiles ieDocFiles = ieDocFilesServiceImpl.getById(refFilePkId);
        if (Objects.isNull(ieDocFiles)) {
            throw new ServiceException("错误的文件ID,不可下载附件!");
        }
        String ftpPath = ieDocFiles.getFtpPath();
        if (StringUtils.isNotEmpty(ftpPath)) {
            IeDocFileHttpEntity ieDocFileHttpEntity = ieDocFileHttpServiceImpl.selectByUid(ftpPath);
            if (Objects.isNull(ieDocFileHttpEntity)) {
                throw new ServiceException("附件的附件ID=" + ftpPath + "对应的记录不存在,请联系管理人员");
            }
            ieDocFileHttpEntity.setFilePath(FILE_ROOT_DIR + ieDocFileHttpEntity.getFilePath());
            return ieDocFileHttpEntity;
        }
        ieDocFiles = ieDocFilesServiceImpl.selectBakFileById(refFilePkId);
        if (Objects.isNull(ieDocFiles)) {
            throw new ServiceException("附件异常，历史附件中的记录缺失!");
        }
        String filePath = storeErpFile(ieDocFiles);
        String uuid = StrUtil.uuid().substring(0, 19);
        IeDocFileHttpEntity ieDocFileHttpEntity = new IeDocFileHttpEntity();
        ieDocFileHttpEntity.setFileName(ieDocFiles.getFiledesc());
        ieDocFileHttpEntity.setFileDate(DateUtils.getNowDate());
        ieDocFileHttpEntity.setFlag(10);
        ieDocFileHttpEntity.setFilePath(filePath);
        ieDocFileHttpEntity.setFileUrl(filePath);
        ieDocFileHttpEntity.setUuid(uuid);
        ieDocFileHttpEntity.setUserNo(String.valueOf(ieDocFiles.getEmpid()));
        ieDocFileHttpEntity.setObjectNo(ieDocFiles.getObjectno());
        ieDocFileHttpServiceImpl.save(ieDocFileHttpEntity);
        ieDocFileHttpEntity.setFilePath(FILE_ROOT_DIR + ieDocFileHttpEntity.getFilePath());
        return ieDocFileHttpEntity;
    }

    /**
     * @param ieDocFiles  附件
     * @return 返回一个文件路径
     */
    private String storeErpFile(IeDocFiles ieDocFiles) throws IOException {
        String objectNo = ieDocFiles.getObjectno();
        String extension = FileUtil.extName(ieDocFiles.getFiledesc());
        if (!org.dromara.common.core.utils.StringUtils.equalsAnyIgnoreCase(extension, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION)) {
            throw new ServiceException("ERROR 文件格式不正确，请上传" + Arrays.toString(MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION) + "格式");
        }
        // 当前文件路径  根目录 +  分隔符 +  年月-日 + 分隔符 + objectNo +  分隔符
        String baseFileDir = FILE_ROOT_DIR + FileUtils.FILE_SEPARATOR +
            DateUtils.dateTimeNow("yyyyMM-dd").replace("-", FileUtils.FILE_SEPARATOR) + FileUtils.FILE_SEPARATOR
            + objectNo + FileUtils.FILE_SEPARATOR;
        /// 创建文件夹
        FileUtils.mkdir(FILE_ROOT_DIR + baseFileDir);
        String uuid = StrUtil.uuid().substring(0, 23);
        String fileFullPath = FILE_ROOT_DIR + baseFileDir + uuid + "-" + ieDocFiles.getFiledesc();
        byte[] bytes = ieDocFiles.getFileinfo();
        Files.write(Paths.get(fileFullPath), bytes);
        return baseFileDir + uuid + "-" + ieDocFiles.getFiledesc();
    }

    /**
     * @param objectNo  单据类型
     * @param file  附件
     * @return 返回一个文件路径
     */
    private String storeErpFile(String objectNo, MultipartFile file) throws IOException {
        if (Objects.isNull(file) || file.isEmpty()) {
            throw new ServiceException("文件是空，不可保存!");
        }
        String extension = FileUtil.extName(file.getOriginalFilename());
        if (!org.dromara.common.core.utils.StringUtils.equalsAnyIgnoreCase(extension, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION)) {
            throw new ServiceException("ERROR 文件格式不正确，请上传" + Arrays.toString(MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION) + "格式");
        }
        // 当前文件路径  根目录 +  分隔符 +  年月-日 + 分隔符 + objectNo +  分隔符
        String baseFileDir = FileUtils.FILE_SEPARATOR + DateUtils.dateTimeNow("yyyyMM-dd").replace("-", FileUtils.FILE_SEPARATOR) + FileUtils.FILE_SEPARATOR + objectNo + FileUtils.FILE_SEPARATOR;
        /// 创建文件夹
        FileUtils.mkdir(FILE_ROOT_DIR + baseFileDir);
        String uuid = StrUtil.uuid().substring(0, 23);
        String fileFullPath = FILE_ROOT_DIR + baseFileDir + uuid + "-" + file.getOriginalFilename();
        byte[] bytes = file.getBytes();
        Files.write(Paths.get(fileFullPath), bytes);
        return baseFileDir + uuid + "-" + file.getOriginalFilename();
    }


    public List<IeDocFiles> getFileItems(String objectNo, String objNo, Long objId) {
        QueryWrapper<IeDocFiles> query = new QueryWrapper<>();
        query.select("pkid", "cono", "objectno", "objId", "objno", "type", "objtype", "filedesc", "rowid", "filename", "ftp_path", "fileclass", "empid", "inputdate", "sysdate", "flag1", "flag2", "uploadDate", "remark", "conamejc", "signpic", "signpos", "signtype", "attachmentid");
        query.eq("objectno", objectNo);
        switch (objectNo) {
            case "PM09":
                query.eq("objno", objNo);
                break;
            case "SD01":
                query.eq("objno", objNo);
                break;
            default:
                query.eq("objno", objNo).eq("objid", objId);
        }
        return ieDocFilesServiceImpl.list(query);
    }

    public List<IeDocFiles> selectPayFileList(String payNo, List<Integer> collect) {
        QueryWrapper<IeDocFiles> query = new QueryWrapper<>();
        query.eq("objectNo", "PM09").eq("objno", payNo).in("pkId", collect);
        return ieDocFilesServiceImpl.list(query);
    }

    public void insertFile(IeDocFiles insertRecord) {
        insertRecord.setCono(ieDocFilesServiceImpl.getCono());
        ieDocFilesServiceImpl.save(insertRecord);
    }

    public void updateFile(IeDocFiles insertRecord) {
        insertRecord.setCono(ieDocFilesServiceImpl.getCono());
        ieDocFilesServiceImpl.updateById(insertRecord);
    }

    public void deleteFileList(List<Integer> collect) {
        ieDocFilesServiceImpl.removeBatchByIds(collect);
    }

    public IeDocFiles getFileById(Long ossId) {
        QueryWrapper<IeDocFiles> query = new QueryWrapper<>();
        query.select("pkid", "cono", "objectno", "objId", "objno", "type", "objtype", "filedesc", "rowid", "filename", "ftp_path as ftpPath", "fileclass", "empid", "inputdate", "sysdate", "flag1", "flag2", "uploadDate", "remark", "conamejc", "signpic", "signpos", "signtype", "attachmentid");
        query.eq("pkId", ossId);
        IeDocFiles one = ieDocFilesServiceImpl.getOne(query);
        if (Objects.isNull(one)) {
            throw new ServiceException("文件数据不存在!");
        }
        String ftpPath = one.getFtpPath();
        if (StringUtils.isEmpty(ftpPath)) {
            // 附加ID 是空 需要从历史库中取获取数据!
            one = ieDocFilesServiceImpl.selectBakFileById(ossId);
            if (Objects.isNull(one)) {
                throw new ServiceException("文件数据不存在! 历史库中也是空!");
            }
            byte[] fileinfo = one.getFileinfo();
            if (Objects.isNull(fileinfo) || fileinfo.length == 0) {
                throw new ServiceException("文件数据不存在! 历史库中也是空!");
            }
        }
        return one;

    }


    public List<IeDocFiles> getFileList(FileDownDto fileDownDto) {
        return ieDocFilesServiceImpl.selectFileList(fileDownDto);
    }

    public IeDocFileHttpEntity getBankRecFile(String payNo, String payFlag) throws IOException {
        String objectNo = "PM09REC";
        IeDocFileHttpEntity ieDocFileHttpEntity = ieDocFileHttpServiceImpl.select(objectNo, payNo);
        if (Objects.nonNull(ieDocFileHttpEntity)) {
            ieDocFileHttpEntity.setFilePath(FILE_ROOT_DIR + ieDocFileHttpEntity.getFilePath());
            return ieDocFileHttpEntity;
        }
        IeDocFiles ieDocFiles = null;
        if ("CBSBANK".equals(payFlag)) {
            ieDocFiles = ieDocFilesServiceImpl.selectPayCbsRecFile(payNo);
        } else if ("NETBANK".equals(payFlag)) {
            ieDocFiles = ieDocFilesServiceImpl.selectPayNingBoRecFile(payNo);
        }
        if (Objects.isNull(ieDocFiles) || Objects.isNull(ieDocFiles.getFileinfo()) || ieDocFiles.getFileinfo().length == 0) {
            throw new ServiceException("当前付款单尚未回写银行回单，请稍后再试!");
        }
        byte[] fileinfo = ieDocFiles.getFileinfo();
        // 当前文件路径  根目录 +  分隔符 +  年月-日 + 分隔符 + objectNo +  分隔符
        String baseFileDir = FileUtils.FILE_SEPARATOR + DateUtils.dateTimeNow("yyyyMM-dd").replace("-", FileUtils.FILE_SEPARATOR)
            + FileUtils.FILE_SEPARATOR + objectNo + FileUtils.FILE_SEPARATOR;
        /// 创建文件夹
        FileUtils.mkdir(FILE_ROOT_DIR + baseFileDir);
        String uuid = StrUtil.uuid().substring(0, 23);
        String fileFullPath = FILE_ROOT_DIR + baseFileDir + uuid + "-" + payNo + ".pdf";
        Files.write(Paths.get(fileFullPath), fileinfo);

        String dbPath = baseFileDir + uuid + "-" + payNo + ".pdf";

        ieDocFileHttpEntity = new IeDocFileHttpEntity();
        ieDocFileHttpEntity.setFileName(uuid + "-" + payNo + ".pdf");
        ieDocFileHttpEntity.setFileDate(DateUtils.getNowDate());
        ieDocFileHttpEntity.setFlag(10);
        ieDocFileHttpEntity.setFilePath(dbPath);
        ieDocFileHttpEntity.setFileUrl(dbPath);
        ieDocFileHttpEntity.setUuid(uuid);
        ieDocFileHttpEntity.setUserNo("REC");
        ieDocFileHttpEntity.setObjectNo(objectNo);
        ieDocFileHttpServiceImpl.save(ieDocFileHttpEntity);
        ieDocFileHttpEntity.setFilePath(FILE_ROOT_DIR + ieDocFileHttpEntity.getFilePath());
        return ieDocFileHttpEntity;

    }
}
