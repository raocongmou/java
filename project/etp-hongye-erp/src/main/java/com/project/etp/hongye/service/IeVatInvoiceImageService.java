package com.project.etp.hongye.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.etp.hongye.entity.EtpFileEntity;
import com.project.etp.hongye.entity.IeVatInvoiceImageCheckEntity;
import com.project.etp.hongye.service.impl.IeVatInvoiceImageCheckServiceImpl;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.util.DateUtil;
import com.project.etp.hongye.vo.qo.InvImgAuthQo;
import com.project.etp.hongye.vo.qo.VatInvoiceImgListQo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 10:52
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class IeVatInvoiceImageService {

    /**
     * 当前单据类型为 PI04 进项发票图片查验
     */
    private final static String OBJECT_NO = "PI04";

    private final static Logger logger = LoggerFactory.getLogger(IeVatInvoiceImageService.class);

    private final FileService fileService;
    private final IeVatInvoiceImageCheckServiceImpl ieVatInvoiceImageCheckServiceImpl;


    public IeVatInvoiceImageService(FileService fileService, IeVatInvoiceImageCheckServiceImpl ieVatInvoiceImageCheckServiceImpl) {
        this.fileService = fileService;
        this.ieVatInvoiceImageCheckServiceImpl = ieVatInvoiceImageCheckServiceImpl;
    }


    /**
     * 上传一个发票文件
     *
     * @param userNo
     * @param multipartFile
     * @return
     */
    public AjaxResult uploadInvoice(String userNo, MultipartFile multipartFile) throws IOException {
        byte[] bytes = multipartFile.getBytes();
        EtpFileEntity entity = new EtpFileEntity();
        entity.setFileName(multipartFile.getOriginalFilename());
        entity.setObjectNo(OBJECT_NO);
        entity.setCreator(userNo);
        entity = fileService.saveInvoiceFile(entity, bytes);
        handleVatInvImg(entity);
        return AjaxResult.success("发票文件上传成功! 发票认证结果请稍后查看.", null);
    }

    /**
     * 查询 列表
     *
     * @param qo
     * @return
     */
    public AjaxResult list(VatInvoiceImgListQo qo) {
        Page<IeVatInvoiceImageCheckEntity> ieVatInvoiceImageCheckEntityPage = ieVatInvoiceImageCheckServiceImpl.selectPage(qo);
        long total = ieVatInvoiceImageCheckEntityPage.getTotal();
        List<IeVatInvoiceImageCheckEntity> records = ieVatInvoiceImageCheckEntityPage.getRecords();
        return AjaxResult.success(total, records);
    }

    public void handleVatInvImg(EtpFileEntity etpFileEntity) {
        IeVatInvoiceImageCheckEntity entity = new IeVatInvoiceImageCheckEntity();
        entity.setImgNo(generateNo(etpFileEntity.getCreator()));
        entity.setAuthDate(etpFileEntity.getInsertDate());
        entity.setFileId(etpFileEntity.getFileId());
        entity.setCreator(etpFileEntity.getCreator());
        entity.setAuthStatus(0);
        entity.setAuthResultSize(0);
        ieVatInvoiceImageCheckServiceImpl.save(entity);
        asyncDoInvAuth(entity);
    }

    public void asyncDoInvAuth(IeVatInvoiceImageCheckEntity entity) {
        logger.info("这里应该异步执行认证的逻辑");
    }


    /**
     * @param userNo
     * @return
     */
    private String generateNo(String userNo) {
        return DateUtil.format(DateUtil.now(), DateUtil.DateFormat.YMDHMS);
    }
}
