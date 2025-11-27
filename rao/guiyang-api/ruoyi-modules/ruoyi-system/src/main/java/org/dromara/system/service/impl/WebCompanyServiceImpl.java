package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.resource.api.domain.RemoteFile;
import org.dromara.system.domain.WebCategory;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.system.service.IIeFilesuploadService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.WebCompanyBo;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.domain.WebCompany;
import org.dromara.system.mapper.WebCompanyMapper;
import org.dromara.system.service.IWebCompanyService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 企业信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-10-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class WebCompanyServiceImpl extends ServiceImpl<WebCompanyMapper, WebCompany> implements IWebCompanyService {

    private final WebCompanyMapper baseMapper;
    private final IIeFilesuploadService ieFilesuploadService;
    @DubboReference
    private RemoteFileService remoteFileService;

    /**
     * 查询企业信息
     *
     * @param companyId 主键
     * @return 企业信息
     */
    @Override
    public WebCompanyVo queryById(Long companyId){
        WebCompanyVo webCompanyVo = baseMapper.selectVoById(companyId);
        List<RemoteFile> remoteFiles = remoteFileService.selectByIds(webCompanyVo.getLogoUrl());
        if (CollUtil.isNotEmpty(remoteFiles)) {
            webCompanyVo.setLogoPath(remoteFiles.get(0).getUrl());
        }else{
            webCompanyVo.setLogoPath(null);
        }
        return webCompanyVo;
    }


    /**
     * 分页查询企业信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业信息分页列表
     */
    @Override
    public TableDataInfo<WebCompanyVo> queryPageList(WebCompanyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WebCompany> lqw = buildQueryWrapper(bo);
        Page<WebCompanyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<WebCompanyVo> listre = result.getRecords();
        CommTools.clearStrBlank(listre);

        //去除字符串属性的前后空格
        CollUtil.map(listre, obj -> {
            //查询oss 文件
            List<RemoteFile> remoteFiles = remoteFileService.selectByIds(obj.getLogoUrl());
            if (CollUtil.isNotEmpty(remoteFiles)) {
                obj.setLogoPath(remoteFiles.get(0).getUrl());
            }else{
                obj.setLogoPath(null);
            }

            return obj;
        },false);


        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的企业信息列表
     *
     * @param bo 查询条件
     * @return 企业信息列表
     */
    @Override
    public List<WebCompanyVo> queryList(WebCompanyBo bo) {
        LambdaQueryWrapper<WebCompany> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<WebCompany> buildQueryWrapper(WebCompanyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WebCompany> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getCompanyId() != null, WebCompany::getCompanyId, bo.getCompanyId());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), WebCompany::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getLogoUrl()), WebCompany::getLogoUrl, bo.getLogoUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), WebCompany::getDescription, bo.getDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), WebCompany::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), WebCompany::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), WebCompany::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getWebsite()), WebCompany::getWebsite, bo.getWebsite());
        lqw.eq(bo.getProductId() != null, WebCompany::getProductId, bo.getProductId());
        lqw.eq(StringUtils.isNotBlank(bo.getLongitude()), WebCompany::getLongitude, bo.getLongitude());
        lqw.eq(StringUtils.isNotBlank(bo.getLatitude()), WebCompany::getLatitude, bo.getLatitude());
        return lqw;
    }

    /**
     * 新增企业信息
     *
     * @param bo 企业信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(WebCompanyBo bo) {
        WebCompany add = MapstructUtils.convert(bo, WebCompany.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCompanyId(add.getCompanyId());
        }

        return flag;
    }

    /**
     * 修改企业信息
     *
     * @param bo 企业信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(WebCompanyBo bo) {
        WebCompany update = MapstructUtils.convert(bo, WebCompany.class);
        if(update.getLogoUrl().equals("null")){
            update.setLogoUrl(null);
        }
        validEntityBeforeSave(update);


        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(WebCompany entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除企业信息信息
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
        List<IeFilesuploadBo> dellieFilesuploadBos = CollUtil.newArrayList();
        CollUtil.map(ids, obj -> {
            WebCompany oldwebCompany = baseMapper.selectOne(new LambdaQueryWrapper<>(WebCompany.class).eq(WebCompany::getCompanyId, obj),false);
            //删除旧的 附件
            if(ObjectUtil.isNotEmpty(oldwebCompany.getLogoUrl()) && ObjectUtil.equals(oldwebCompany.getLogoUrl(), "0")){
                IeFilesuploadVo ieFilesuploadVo = ieFilesuploadService.queryById(Long.valueOf(oldwebCompany.getLogoUrl()));
                if(ObjectUtil.isNotEmpty(ieFilesuploadVo)){
                    IeFilesuploadBo oldIeFilesupload = BeanUtil.toBean(ieFilesuploadVo, IeFilesuploadBo.class);
                    dellieFilesuploadBos.add(oldIeFilesupload);

                }
            }

            return obj;
        },false);

        if(ObjectUtil.isNotEmpty(dellieFilesuploadBos)){
            ieFilesuploadService.delall(dellieFilesuploadBos);
        }



        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param WebCompanyBos
     * @return
    */
    @Override
    public boolean insertBatch(List<WebCompanyBo> WebCompanyBos) {
        List<WebCompany> WebCompanys = BeanUtil.copyToList(WebCompanyBos, WebCompany.class);
        return baseMapper.saveBatchCom(WebCompanys);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int add(JSONObject param) {
        WebCompanyBo main = BeanUtil.toBean(param.get("main"), WebCompanyBo.class);


        IeFilesuploadBo fileuploud = BeanUtil.toBean(param.get("fileuploud"), IeFilesuploadBo.class);
        if (ObjectUtil.isNotEmpty(fileuploud)){
            fileuploud.setDocentry(main.getCompanyId());
            fileuploud.setObjectno("webcom");
            ieFilesuploadService.insertByBo(fileuploud);
            main.setLogoUrl(String.valueOf(fileuploud.getOssid()));
        }

        Boolean b = this.insertByBo(main);

        return b?1:0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {
        WebCompanyBo main = BeanUtil.toBean(param.get("main"), WebCompanyBo.class);

//        main.setLogoUrl(null);


        IeFilesuploadBo fileuploud = BeanUtil.toBean(param.get("fileuploud"), IeFilesuploadBo.class);
        if (ObjectUtil.isNotEmpty(fileuploud)){
            WebCompany oldwebCompany = baseMapper.selectOne(new LambdaQueryWrapper<>(WebCompany.class).eq(WebCompany::getCompanyId, main.getCompanyId()));
            //删除旧的 附件
            if(ObjectUtil.isNotEmpty(oldwebCompany.getLogoUrl()) && !ObjectUtil.equals(oldwebCompany.getLogoUrl(), "0")){
                IeFilesuploadVo ieFilesuploadVo = ieFilesuploadService.queryByOssId(Long.valueOf(oldwebCompany.getLogoUrl()));
                if(ObjectUtil.isNotEmpty(ieFilesuploadVo)){
                    IeFilesuploadBo oldIeFilesupload = BeanUtil.toBean(ieFilesuploadVo, IeFilesuploadBo.class);
                    List<IeFilesuploadBo> dellieFilesuploadBos = CollUtil.newArrayList(oldIeFilesupload);
                    ieFilesuploadService.delall(dellieFilesuploadBos);
                }
            }

            // 新增 附件
            fileuploud.setDocentry(main.getCompanyId());
            fileuploud.setObjectno("webcom");
            ieFilesuploadService.insertByBo(fileuploud);
            main.setLogoUrl(String.valueOf(fileuploud.getOssid()));
        }

        Boolean b = this.updateByBo(main);

        return b?1:0;
    }

    /**
     * 修改状态
     * @param companyId
     * @param status
     * @return
     */
    @Override
    public int updateStatus(Long companyId, Integer status) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<WebCompany>()
                .set(WebCompany::getStatus, status)
                .eq(WebCompany::getCompanyId, companyId));
    }
}
