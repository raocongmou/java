package org.dromara.system.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.service.impl.IeDocFilesServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ErpIeDocFilesService {

    private final IeDocFilesServiceImpl ieDocFilesServiceImpl;

    public ErpIeDocFilesService(IeDocFilesServiceImpl ieDocFilesServiceImpl) {
        this.ieDocFilesServiceImpl = ieDocFilesServiceImpl;
    }

    public List<IeDocFiles> getFileItems(String objectNo, String objNo, Long objId) {
        QueryWrapper<IeDocFiles> query = new QueryWrapper<>();
        query.select("pkid", "cono", "objectno", "objId", "objno", "type", "objtype", "filedesc",
            "rowid", "filename", "ftp_path", "fileclass", "empid", "inputdate", "sysdate", "flag1", "flag2",
            "uploadDate", "remark", "conamejc", "signpic", "signpos", "signtype", "attachmentid");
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
        query.eq("objectNo", "PM09").eq("payNo", payNo).in("pkId", collect);
        return ieDocFilesServiceImpl.list(query);
    }

    public void insertFile(IeDocFiles insertRecord) {
        ieDocFilesServiceImpl.save(insertRecord);
    }

    public void updateFile(IeDocFiles insertRecord) {
        ieDocFilesServiceImpl.updateById(insertRecord);
    }

    public void deleteFileList(List<Integer> collect) {
        ieDocFilesServiceImpl.removeBatchByIds(collect);
    }

    public IeDocFiles getFileById(Long ossId) {
        QueryWrapper<IeDocFiles> query = new QueryWrapper<>();
        query.select("pkid", "cono", "objectno", "objId", "objno", "type", "objtype", "filedesc",
            "rowid", "filename", "ftp_path as ftpPath", "fileclass", "empid", "inputdate", "sysdate", "flag1", "flag2",
            "uploadDate", "remark", "conamejc", "signpic", "signpos", "signtype", "attachmentid");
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
}
