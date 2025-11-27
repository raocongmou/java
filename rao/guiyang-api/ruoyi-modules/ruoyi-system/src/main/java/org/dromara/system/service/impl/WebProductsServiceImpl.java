package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.fastjson2.JSONArray;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.utils.MapstructUtils;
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
import org.dromara.system.domain.WebCompany;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.bo.WebCompanyBo;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.service.IIeFilesuploadService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.WebProductsBo;
import org.dromara.system.domain.vo.WebProductsVo;
import org.dromara.system.domain.WebProducts;
import org.dromara.system.mapper.WebProductsMapper;
import org.dromara.system.service.IWebProductsService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 产品主Service业务层处理
 *
 * @author Xsx
 * @date 2025-10-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class WebProductsServiceImpl extends ServiceImpl<WebProductsMapper, WebProducts> implements IWebProductsService {

    private final IIeFilesuploadService ieFilesuploadService;
    private final WebProductsMapper baseMapper;
    @DubboReference
    private RemoteFileService remoteFileService;

    /**
     * 查询产品主
     *
     * @param productsId 主键
     * @return 产品主
     */
    @Override
    public WebProductsVo queryById(Long productsId){
        WebProductsVo webProductsVo = baseMapper.selectVoByIdEx(productsId);
        List<RemoteFile> remoteFiles = remoteFileService.selectByIds(webProductsVo.getImageUrl());
        if (CollUtil.isNotEmpty(remoteFiles)) {
            webProductsVo.setImagePath(remoteFiles.get(0).getUrl());
        }else{
            webProductsVo.setImagePath(null);
        }
        return webProductsVo;
    }

    /**
     * 分页查询产品主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 产品主分页列表
     */
    @Override
    public TableDataInfo<WebProductsVo> queryPageList(WebProductsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WebProducts> lqw = buildQueryWrapper(bo);
        pageQuery.setOrderByColumn("p.order_num,p.productsId");
        pageQuery.setIsAsc("desc");
        Page<WebProductsVo> page = pageQuery.build();
//        page.addOrder(OrderItem.desc("createTime"));  // 这里的排序才会生效

        Page<WebProductsVo> result = baseMapper.selectVoPageEx(page, lqw);

        List<WebProductsVo> listre = result.getRecords();
        CommTools.clearStrBlank(listre);
        //去除字符串属性的前后空格
        CollUtil.map(listre, obj -> {
            //查询oss 文件
            List<RemoteFile> remoteFiles = remoteFileService.selectByIds(obj.getImageUrl());
            if (CollUtil.isNotEmpty(remoteFiles)) {
                obj.setImagePath(remoteFiles.get(0).getUrl());
            }else{
                obj.setImagePath(null);
            }

            return obj;
        },false);

        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的产品主列表
     *
     * @param bo 查询条件
     * @return 产品主列表
     */
    @Override
    public List<WebProductsVo> queryList(WebProductsBo bo) {
        LambdaQueryWrapper<WebProducts> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<WebProducts> buildQueryWrapper(WebProductsBo bo) {
//        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WebProducts> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getProductsId() != null, WebProducts::getProductsId, bo.getProductsId());
        lqw.like(StringUtils.isNotBlank(bo.getProductName()), WebProducts::getProductName, bo.getProductName());
        lqw.eq(bo.getCategoryId() != null, WebProducts::getCategoryId, bo.getCategoryId());
        lqw.eq(StringUtils.isNotBlank(bo.getImageUrl()), WebProducts::getImageUrl, bo.getImageUrl());
//        lqw.eq(bo.getCompanyId() != null, WebProducts::getCompanyId, bo.getCompanyId());
        lqw.apply(bo.getCompanyId() != null, "p.companyId = {0}", bo.getCompanyId());

        return lqw;
    }

    /**
     * 新增产品主
     *
     * @param bo 产品主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(WebProductsBo bo) {
        WebProducts add = MapstructUtils.convert(bo, WebProducts.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setProductsId(add.getProductsId());
        }
        return flag;
    }

    /**
     * 修改产品主
     *
     * @param bo 产品主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(WebProductsBo bo) {
        WebProducts update = MapstructUtils.convert(bo, WebProducts.class);
        validEntityBeforeSave(update);
        if(update.getImageUrl().equals("null")){
            update.setImageUrl(null);
        }
        return baseMapper.updateById(update) > 0;

    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(WebProducts entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除产品主信息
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
            WebProducts oldwebProducts = baseMapper.selectOne(new LambdaQueryWrapper<>(WebProducts.class).eq(WebProducts::getProductsId, obj),false);
            //删除旧的 附件
            if(ObjectUtil.isNotEmpty(oldwebProducts.getImageUrl()) && ObjectUtil.equals(oldwebProducts.getImageUrl(), "0")){
                IeFilesuploadVo ieFilesuploadVo = ieFilesuploadService.queryById(Long.valueOf(oldwebProducts.getImageUrl()));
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
     * @param WebProductsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<WebProductsBo> WebProductsBos) {
        List<WebProducts> WebProductss = BeanUtil.copyToList(WebProductsBos, WebProducts.class);
        return baseMapper.saveBatchCom(WebProductss);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int add(cn.hutool.json.JSONObject param) {
        WebProductsBo main = BeanUtil.toBean(param.get("main"), WebProductsBo.class);


        IeFilesuploadBo fileuploud = BeanUtil.toBean(param.get("fileuploud"), IeFilesuploadBo.class);
        if (ObjectUtil.isNotEmpty(fileuploud)){
            fileuploud.setDocentry(main.getCompanyId());
            fileuploud.setObjectno("webpdt");
            ieFilesuploadService.insertByBo(fileuploud);
            main.setImageUrl(String.valueOf(fileuploud.getOssid()));
        }

        Boolean b = this.insertByBo(main);

        return b?1:0;
    }

    /**
     * 修改状态
     * @param productsId
     * @param status
     * @return
     */
    @Override
    public int updateStatus(Long productsId, Integer status) {
        return baseMapper.update(null,
            new LambdaUpdateWrapper<WebProducts>()
                .set(WebProducts::getStatus, status)
                .eq(WebProducts::getProductsId, productsId));
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {
        WebProductsBo main = BeanUtil.toBean(param.get("main"), WebProductsBo.class);

        //main.setImageUrl( null);


        IeFilesuploadBo fileuploud = BeanUtil.toBean(param.get("fileuploud"), IeFilesuploadBo.class);
        if (ObjectUtil.isNotEmpty(fileuploud)){
            WebProducts oldwebProducts = baseMapper.selectOne(new LambdaQueryWrapper<>(WebProducts.class).eq(WebProducts::getProductsId, main.getProductsId()));
            //删除旧的 附件
            if(ObjectUtil.isNotEmpty(oldwebProducts.getImageUrl()) && !ObjectUtil.equals(oldwebProducts.getImageUrl(), "0")){
                IeFilesuploadVo ieFilesuploadVo = ieFilesuploadService.queryByOssId(Long.valueOf(oldwebProducts.getImageUrl()));
                if(ObjectUtil.isNotEmpty(ieFilesuploadVo)){
                    IeFilesuploadBo oldIeFilesupload = BeanUtil.toBean(ieFilesuploadVo, IeFilesuploadBo.class);
                    List<IeFilesuploadBo> dellieFilesuploadBos = CollUtil.newArrayList(oldIeFilesupload);
                    ieFilesuploadService.delall(dellieFilesuploadBos);
                }
            }

            // 新增 附件
            fileuploud.setDocentry(main.getProductsId());
            fileuploud.setObjectno("webpdt");
            ieFilesuploadService.insertByBo(fileuploud);
            main.setImageUrl(String.valueOf(fileuploud.getOssid()));
        }

        Boolean b = this.updateByBo(main);

        return b?1:0;
    }
}
