package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.dto.FileDownDto;
import org.dromara.system.mapper.IeDocFilesMapper;
import org.dromara.system.service.IeDocFilesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/**
 * @author XSX
 * @description 针对表【ie_doc_files】的数据库操作Service实现
 * @createDate 2025-01-08 16:23:27
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeDocFilesServiceImpl extends ServiceImpl<IeDocFilesMapper, IeDocFiles>
    implements IeDocFilesService {

    @Autowired
    private IeDocFilesMapper ieDocFilesMapper;

    @Override
    public String getCono() {
        return ieDocFilesMapper.getCono();
    }

    @Override
    public List<IeDocFiles> getlist(IeFilesuploadBo bo) {
        LambdaQueryWrapper<IeDocFiles> objectLambdaQueryWrapper = Wrappers.lambdaQuery();
        objectLambdaQueryWrapper.eq(IeDocFiles::getObjectno, bo.getObjectno());
        objectLambdaQueryWrapper.eq(bo.getDocentry() != null, IeDocFiles::getObjid, bo.getDocentry());
        objectLambdaQueryWrapper.eq(bo.getObjno() != null, IeDocFiles::getObjno, bo.getObjno());
        objectLambdaQueryWrapper.select(IeDocFiles::getAttachmentid);
        return this.list(objectLambdaQueryWrapper);
    }

    public IeDocFiles getOneDoc(Wrapper<IeDocFiles> queryWrapper) {
        return this.getOne(queryWrapper);
    }


    /**
     * 批量修改
     * @param boList
     * @return
     */
    @DS("sqlserverdb")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public boolean updateByList(List<IeFilesuploadBo> boList) {
        //更新到ie_doc_files表中
        //  List<String> ossids = CollUtil.getFieldValues(boList, "fileurl", String.class);
        if (CollectionUtils.isEmpty(boList)) {
            return false;
        }
        for (int i = 0; i < boList.size(); i++) {
            IeFilesuploadBo ieFilesuploadBo = boList.get(i);
            String fileurl = ieFilesuploadBo.getFileurl();
            if (StringUtils.isEmpty(fileurl)) {
                continue;
            }
            QueryWrapper<IeDocFiles> objectQueryWrapper = new QueryWrapper<>();
            objectQueryWrapper.eq("ftp_path", fileurl);
            IeDocFiles one = getOne(objectQueryWrapper);
            if (Objects.isNull(one)) {
                continue;
            }
            one.setObjectno(ieFilesuploadBo.getObjectno());
            one.setObjid(Convert.toInt(ieFilesuploadBo.getDocentry()));
            one.setObjno(ieFilesuploadBo.getObjno());
            one.setFileclass(ieFilesuploadBo.getFileclass());
            updateById(one);
        }
        return true;
    }

    /**
     * 批量删除
     * @param boList
     */
    @DS("sqlserverdb")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void delByList(List<IeFilesuploadBo> boList) {
        List<Long> ossids = CollUtil.getFieldValues(boList, "fileurl", Long.class);
        QueryWrapper<IeDocFiles> objectQueryWrapper = new QueryWrapper<>();
        objectQueryWrapper.in("ftp_path", ossids);
        this.remove(objectQueryWrapper);

    }

    @DS("sqlserverdb")
    public IeDocFiles selectBakFileById(Long ossId) {
        return getBaseMapper().selectBakFileById(ossId);
    }

    @DS("sqlserverdb")
    public List<IeDocFiles> selectFileList(FileDownDto fileDownDto) {
        QueryWrapper<IeDocFiles> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("objectNo", fileDownDto.getObjectNo())
            .eq("objId", fileDownDto.getObjId())
            .eq("objNo", fileDownDto.getObjNo());
        return this.list(queryWrapper);
    }

    public IeDocFiles selectPayNingBoRecFile(String payNo) {
        return getBaseMapper().selectPayNingBoRecFile(payNo);
    }

    public IeDocFiles selectPayCbsRecFile(String payNo) {
        return getBaseMapper().selectPayCbsRecFile(payNo);
    }
}




