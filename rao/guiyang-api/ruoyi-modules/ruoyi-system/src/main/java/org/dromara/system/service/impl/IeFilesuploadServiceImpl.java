package org.dromara.system.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.HhywWarehousesBo;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.HhywWarehousesVo;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.system.mapper.IeFilesuploadMapper;
import org.dromara.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 通用单据附件Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-02
 */
@RequiredArgsConstructor
@DS("master")
@Service
public class IeFilesuploadServiceImpl implements IIeFilesuploadService {

    private final IeFilesuploadMapper baseMapper;




    /**
     * 查询通用单据附件
     *
     * @param id 主键
     * @return 通用单据附件
     */
    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public IeFilesuploadVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public IeFilesuploadVo queryByOssId(Long ossid){
        LambdaQueryWrapper<IeFilesupload> lqw = Wrappers.lambdaQuery(IeFilesupload.class);
        lqw.eq(IeFilesupload::getOssid, ossid);
        return baseMapper.selectVoOne(lqw,false);
    }

    /**
     * 分页查询通用单据附件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 通用单据附件分页列表
     */
    @Override
    public TableDataInfo<IeFilesuploadVo> queryPageList(IeFilesuploadBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeFilesupload> lqw = buildQueryWrapper(bo);
        Page<IeFilesuploadVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的通用单据附件列表
     *
     * @param bo 查询条件
     * @return 通用单据附件列表
     */
    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public List<IeFilesuploadVo> queryList(IeFilesuploadBo bo) {
        LambdaQueryWrapper<IeFilesupload> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoListEx(lqw);
    }

    private LambdaQueryWrapper<IeFilesupload> buildQueryWrapper(IeFilesuploadBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeFilesupload> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDocentry() != null, IeFilesupload::getDocentry, bo.getDocentry());
        lqw.eq(bo.getOssid() != null, IeFilesupload::getOssid, bo.getOssid());
        lqw.eq(StringUtils.isNotBlank(bo.getFileurl()), IeFilesupload::getFileurl, bo.getFileurl());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IeFilesupload::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getFileSuffix()), IeFilesupload::getFileSuffix, bo.getFileSuffix());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), IeFilesupload::getObjectno, bo.getObjectno());
        lqw.eq(StringUtils.isNotBlank(bo.getObjno()), IeFilesupload::getObjno, bo.getObjno());
        return lqw;
    }

    /**
     * 新增通用单据附件
     *
     * @param bo 通用单据附件
     * @return 是否新增成功
     */
    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public Boolean insertByBo(IeFilesuploadBo bo) {

        IeFilesupload add = MapstructUtils.convert(bo, IeFilesupload.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改通用单据附件
     *
     * @param bo 通用单据附件
     * @return 是否修改成功
     */
    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public Boolean updateByBo(IeFilesuploadBo bo) {
        IeFilesupload update = MapstructUtils.convert(bo, IeFilesupload.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeFilesupload entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除通用单据附件信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Autowired
    private IeDocFilesServiceImpl ieDocFilesService;
    /**
     * 批量写入附件表ie_filesupload
     * @param boList
     * @return
     */
    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public Boolean addall(List<IeFilesuploadBo> boList) {

//        if(!ieDocFilesService.updateByList(boList)){
//            return false;
//        }

        List<IeFilesupload> ieFilesuploads = BeanUtil.copyToList(boList, IeFilesupload.class);
        return baseMapper.insertBatch(ieFilesuploads);
    }


    @DubboReference
    private RemoteFileService remoteFileService;
    /**
     * 批量删除数据
     *
     * @param boList
     * @return
     */

    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int delall(List<IeFilesuploadBo> boList) {

//        ieDocFilesService.delByList(boList);
        //删除实际OSS上的的附件
        List<Long> ossids= CollUtil.getFieldValues(boList, "ossid", Long.class);
        List<String> fileurl = CollUtil.getFieldValues(boList, "fileurl", String.class);


        remoteFileService.deleteWithValidByIds(ossids,false);
        remoteFileService.deleteFileDetails(fileurl);

//        ThreadUtil.execAsync(()->{
//            QueryWrapper<IeFilesupload> qw = new QueryWrapper<>();
//            qw.in("ossid",ossids);
//            baseMapper.delete(qw);
//        });


        List<Long> ids= CollUtil.getFieldValues(boList, "id", Long.class);
        QueryWrapper<IeFilesupload> delqw = new QueryWrapper<>();
        delqw.in("id",ids);
        return baseMapper.delete(delqw);
    }





    /**
     * 根据objno查询ie_filesupload
     * @param docentry
     * @return
     */
    @Override
    public List<IeFilesupload> getListByObjno(Long docentry) {

        //查询 ie_doc_files 表,然后返回
        LambdaQueryWrapper<IeFilesupload> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeFilesupload::getDocentry, docentry);
        return baseMapper.selectList(lqw);
    }

    /**
     * 根据id查询列表
     * @param ids
     * @return
     */
    @Override
    public List<IeFilesupload> getListByid(List<Long> ids) {
        //查询 ie_doc_files 表,然后返回
        LambdaQueryWrapper<IeFilesupload> lqw = Wrappers.lambdaQuery();
        lqw.in(IeFilesupload::getId, ids);
        return baseMapper.selectList(lqw);
    }

    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class,propagation= Propagation.REQUIRES_NEW)
    public void edit(JSONObject param, IeInvoicesBo ieInvoicesBo) {
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(ieInvoicesBo.getInvsid());
                obj.setObjno(ieInvoicesBo.getInvoiceNo());
                return obj;
            }, false);

            this.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            this.delall(ieFilesuploads_del);
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeFilesupload> qw = new QueryWrapper<>();
        qw.in("objno", Convert.toList(invoiceNos));
        List<IeFilesupload> ieFilesuploads = baseMapper.selectList(qw);
        if (CollUtil.isNotEmpty(ieFilesuploads)){
            this.delall(BeanUtil.copyToList(ieFilesuploads, IeFilesuploadBo.class));
        }

    }

    @Override
    public List<IeFilesuploadVo> getList(Long[] attachmentid) {
        QueryWrapper<IeFilesupload> objectQueryWrapper = new QueryWrapper<>();

        objectQueryWrapper.in("ossid",attachmentid);

        List<IeFilesuploadVo> ieFilesuploadVos = baseMapper.selectVoList(objectQueryWrapper);
        return ieFilesuploadVos;
    }

    /**
     * 拷贝文件
     *
     * @param ieFilesuploadVos
     * @return
     */
    @Override
    public List<IeFilesuploadVo> copyfile(List<IeFilesuploadVo> ieFilesuploadVos){
        for (IeFilesuploadVo file :ieFilesuploadVos) {
            String fileurl = file.getFileurl();
            HashMap<String, Object> copyfile = remoteFileService.copyfile(fileurl);
            file.setOssid(Convert.toLong(copyfile.get("ossid")));
            file.setFileurl(Convert.toStr(copyfile.get("fileurl")));
            file.setDocentry(null);
        }
        return ieFilesuploadVos;
    }

    /**
     *
     * @param oldinvoiceno
     * @param invoiceno
     */
    @Override
    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void updateInvoiceNo(String oldinvoiceno, String invoiceno) {
        LambdaUpdateWrapper<IeFilesupload> luw = Wrappers.lambdaUpdate(IeFilesupload.class);
        luw.eq(IeFilesupload::getObjno, oldinvoiceno);
        luw.set(IeFilesupload::getObjno, invoiceno);
        Db.update(luw);
    }

    /**
     * 检查用户是否有权限下载
     *
     * @param filesuploadVo
     * @return
     */
    @Override
    public boolean checkuser(IeFilesuploadVo filesuploadVo) {
        if (StpUtil.hasPermission("system:invpending:audit") || StpUtil.hasPermission("system:fileprocess:audit")){
            return true;
        }
        String objectno = filesuploadVo.getObjectno();
        if (ObjectUtil.isEmpty(objectno)) {
            throw new ServiceException("找不到单据类型");
        }
        if (ObjectUtil.equals(objectno, "PM09")) {
            //付款单
            ErpIePaymentService bean = SpringUtils.getBean(ErpIePaymentService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("PayNo", filesuploadVo.getObjno());
            return bean.checkUser(map);
        } else if (ObjectUtil.equals(objectno, "JS20")) {
            //出口结算单
            IIeJiesuanSService bean = SpringUtils.getBean(IIeJiesuanSService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("SID", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);
        }  else if (ObjectUtil.equals(objectno, "SU03")) {
            //融资管理  IeFinancManagements
            IIeFinancManagementsService bean = SpringUtils.getBean(IIeFinancManagementsService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("pkid", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        } else if (ObjectUtil.equals(objectno, "SD01")) {
            //出口单证
            VIeInvoicesService bean = SpringUtils.getBean(VIeInvoicesService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("InvoiceNo", Convert.toStr(filesuploadVo.getObjno()));
            return bean.checkUser(map);

        } else if (ObjectUtil.equals(objectno, "PM02")) {
            //国内采购合同
            IIePurchaseordersService bean = SpringUtils.getBean(IIePurchaseordersService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("PONo", Convert.toStr(filesuploadVo.getObjno()));
            return bean.checkUser(map);

        } else if (ObjectUtil.equals(objectno, "PI01")) {
            //采购发票登记
            IIePoinvoicesService bean = SpringUtils.getBean(IIePoinvoicesService.class);
            HashMap<String, Object> map = MapUtil.newHashMap();
            map.put("POInvoiceNo", Convert.toStr(filesuploadVo.getObjno()));
            return bean.checkUser(map);

        } else if (ObjectUtil.equals(objectno, "PM30")) {
            //进口协议
            IHhywProtocollocService bean = SpringUtils.getBean(IHhywProtocollocService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("pkid", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "SM17") ){
            //进口到单
            IHhywImpnoticsService bean = SpringUtils.getBean(IHhywImpnoticsService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("ImpNoticsId", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if(ObjectUtil.equals(objectno, "LC04")){
            //进口信用证
            IHhywImpnoticsService bean = SpringUtils.getBean(IHhywImpnoticsService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("ImpNoticsId", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUserLC(map);

        } else if (ObjectUtil.equals(objectno, "SM14")) {
            //进口订单
            IHhywImpcontractsService bean = SpringUtils.getBean(IHhywImpcontractsService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("impordersid", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "PM07") || ObjectUtil.equals(objectno, "PM08")) {
            // 出入库单
            IHhywWarehousesService bean = SpringUtils.getBean(IHhywWarehousesService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("WareHsId", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "JS02")) {
            //进口结算单
            IHhywImpinvSettlesService bean = SpringUtils.getBean(IHhywImpinvSettlesService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("pkid", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "PM26")) {
            //国内销售开票
            IHhywIsinvoicesService bean = SpringUtils.getBean(IHhywIsinvoicesService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("docentry", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "HR01")){
            //合作方管理  HR01
            return true;

        }else if (ObjectUtil.equals(objectno, "tmppend")){
            //出口单证受理
            IIeInvoicespendingService bean = SpringUtils.getBean(IIeInvoicespendingService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("InvoiceNo", Convert.toStr(filesuploadVo.getObjno()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "SU01")){
            //收汇水单
            IIeSettlementsService bean = SpringUtils.getBean(IIeSettlementsService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("pkid", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }else if (ObjectUtil.equals(objectno, "SM14pend")){
            //进口订单受理
            IHhywEmpcontractsacceptService bean = SpringUtils.getBean(IHhywEmpcontractsacceptService.class);
            HashMap<String, String> map = MapUtil.newHashMap();
            map.put("empordersid", Convert.toStr(filesuploadVo.getDocentry()));
            return bean.checkUser(map);

        }

        return false;
    }


}
