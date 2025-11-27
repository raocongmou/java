package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.mapper.IeFilesuploadMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 通用单据附件Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-02
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeFilesuploadServiceImpl {

    private final IeFilesuploadMapper baseMapper;


    @Autowired
    private IeDocFilesServiceImpl ieDocFilesService;

    /**
     * 批量写入附件表ie_filesupload
     * @param boList
     * @return
     */

    @DS("sqlserverdb")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public Boolean addall(List<IeFilesuploadBo> boList) {
        return ieDocFilesService.updateByList(boList);
//        if (!) {
//            return false;
//        }
//
//        List<IeFilesupload> ieFilesuploads = BeanUtil.copyToList(boList, IeFilesupload.class);
//        return baseMapper.insertBatch(ieFilesuploads);
    }


    /**
     * 批量删除数据
     *
     * @param boList
     * @return
     */


    @DS("sqlserverdb")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int delall(List<IeFilesuploadBo> boList) {

        ieDocFilesService.delByList(boList);
        return 0;
//        //删除实际OSS上的的附件
//        List<Long> ossids = CollUtil.getFieldValues(boList, "ossid", Long.class);
//        List<String> fileurl = CollUtil.getFieldValues(boList, "fileurl", String.class);
//
////        ThreadUtil.execAsync(()->{
////            QueryWrapper<IeFilesupload> qw = new QueryWrapper<>();
////            qw.in("ossid",ossids);
////            baseMapper.delete(qw);
////        });
//
//
//        List<Long> ids = CollUtil.getFieldValues(boList, "id", Long.class);
//        QueryWrapper<IeFilesupload> delqw = new QueryWrapper<>();
//        delqw.in("id", ids);
//        return baseMapper.delete(delqw);
    }


    @DS("sqlserverdb")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void removeallByinvoiceNos(String[] invoiceNos) {
        throw new RuntimeException("操作错误! 删除的时候缺少单据类型。");
    }

}
