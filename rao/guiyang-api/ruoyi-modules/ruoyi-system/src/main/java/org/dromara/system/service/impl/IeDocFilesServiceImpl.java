package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.mapper.IeDocFilesMapper;
import org.dromara.system.service.IeDocFilesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author XSX
* @description 针对表【ie_doc_files】的数据库操作Service实现
* @createDate 2025-01-08 16:23:27
*/
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeDocFilesServiceImpl extends ServiceImpl<IeDocFilesMapper, IeDocFiles>
    implements IeDocFilesService{

    @Autowired
    private IeDocFilesMapper ieDocFilesMapper;

    @Override
    public String getCono(){
        return ieDocFilesMapper.getCono();
    }

    @Override
    public List<IeDocFiles> getlist(IeFilesuploadBo bo) {
        LambdaQueryWrapper<IeDocFiles> objectLambdaQueryWrapper = Wrappers.lambdaQuery();
        objectLambdaQueryWrapper.eq(IeDocFiles::getObjectno,bo.getObjectno());
        objectLambdaQueryWrapper.eq(bo.getDocentry() != null,IeDocFiles::getObjid,bo.getDocentry());
        objectLambdaQueryWrapper.eq(bo.getObjno() !=null,IeDocFiles::getObjno,bo.getObjno());
        objectLambdaQueryWrapper.select(IeDocFiles::getAttachmentid);
        return this.list(objectLambdaQueryWrapper);
    }

    public IeDocFiles getOneDoc(Wrapper<IeDocFiles> queryWrapper){
        return this.getOne(queryWrapper);
    }


    /**
     * 批量修改
     * @param boList
     * @return
     */
    @DS("kingbase")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public boolean updateByList(List<IeFilesuploadBo> boList){
        //更新到ie_doc_files表中
        List<Long> ossids= CollUtil.getFieldValues(boList, "ossid", Long.class);
        QueryWrapper<IeDocFiles> objectQueryWrapper = new QueryWrapper<>();
        objectQueryWrapper.in("attachmentid",ossids);
        List<IeDocFiles> docFiles = this.list(objectQueryWrapper);
        if (CollUtil.isEmpty(docFiles)){
            return false;
        }
        //循环上传信息，修改IeDocFiles列表的数据
        for (IeFilesuploadBo bo : boList) {
            IeDocFiles doc = CollUtil.findOneByField(docFiles, "attachmentid", bo.getOssid());
            doc.setObjectno(bo.getObjectno());
            doc.setObjid(Convert.toInt(bo.getDocentry()));
            doc.setObjno(bo.getObjno());
            doc.setFileclass(bo.getFileclass());
        }

        return this.saveOrUpdateBatch(docFiles);

    }

    /**
     * 批量删除
     * @param boList
     */
    @DS("kingbase")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public void delByList(List<IeFilesuploadBo> boList) {
        List<Long> ossids= CollUtil.getFieldValues(boList, "ossid", Long.class);
        QueryWrapper<IeDocFiles> objectQueryWrapper = new QueryWrapper<>();
        objectQueryWrapper.in("attachmentid",ossids);
        this.remove(objectQueryWrapper);

    }
}




