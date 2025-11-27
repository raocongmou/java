package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.CrmRecordContact;
import org.dromara.system.domain.FaFacrmCustomer;
import org.dromara.system.domain.bo.FaFacrmCustomerBo;
import org.dromara.system.domain.bo.TransferBo;
import org.dromara.system.domain.vo.CrmRecordContactVo;
import org.dromara.system.domain.vo.FaFacrmCustomerImportVo;
import org.dromara.system.domain.vo.FaFacrmCustomerVo;
import org.dromara.system.enums.FollowTypeEnum;
import org.dromara.system.enums.IndustryEnum;
import org.dromara.system.enums.NumberEnum;
import org.dromara.system.enums.SourceEnum;
import org.dromara.system.mapper.CrmRecordContactMapper;
import org.dromara.system.mapper.FaFacrmCustomerMapper;
import org.dromara.system.service.IFaFacrmCustomerService;
import org.dromara.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 客户Service业务层处理
 *
 * @author LionLi
 * @date 2025-08-01
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class FaFacrmCustomerServiceImpl extends ServiceImpl<FaFacrmCustomerMapper, FaFacrmCustomer> implements IFaFacrmCustomerService {

    private final FaFacrmCustomerMapper baseMapper;
    private final ISysUserService sysUserService;
    private final CrmRecordContactMapper crmRecordContactMapper;

    /**
     * 查询客户
     *
     * @param id 主键
     * @return 客户
     */
    @Override
    public FaFacrmCustomerVo queryById(Long id){
        LambdaQueryWrapper<FaFacrmCustomer> lqw = Wrappers.lambdaQuery();
        LambdaQueryWrapper<FaFacrmCustomer> wrapper = lqw.eq(FaFacrmCustomer::getId, id)
            .isNull(FaFacrmCustomer::getDeleteTime);

        FaFacrmCustomerVo vo = baseMapper.selectVoOne(wrapper);

        LambdaQueryWrapper<CrmRecordContact> wrapper1 = Wrappers.lambdaQuery();
        wrapper1.eq(CrmRecordContact::getRelationId, vo.getId());
        List<CrmRecordContactVo> crmVoList = crmRecordContactMapper.selectVoList(wrapper1);

        Set<Long> creatorSet = crmVoList.stream().map(CrmRecordContactVo::getCreator).filter(Objects::nonNull).map(Long::valueOf).collect(Collectors.toSet());
        Map<Long, String> creatorMap = sysUserService.queryUserMap(creatorSet);

        List<CrmRecordContactVo> followUpList = new ArrayList<>();
        List<CrmRecordContactVo> linkmanList = new ArrayList<>();
        crmVoList.forEach(crmVo -> {
            if (ObjectUtil.equal(1L, crmVo.getRecordType())) {
                CrmRecordContactVo followUp = new CrmRecordContactVo();
                followUp.setId(crmVo.getId());
                followUp.setFileUrl(crmVo.getFileUrl());
                followUp.setFollowContent(crmVo.getFollowContent());
                followUp.setOssid(crmVo.getOssid());
                if (ObjectUtil.isNotEmpty(crmVo.getCreator()) && creatorMap.containsKey(Long.valueOf(crmVo.getCreator()))) {
                    followUp.setCreatorName(creatorMap.get(Long.valueOf(crmVo.getCreator())));
                }
                followUp.setCreateTime(crmVo.getCreateTime());
                followUp.setNextFollowTime(crmVo.getNextFollowTime());
                if (ObjectUtil.isNotEmpty(crmVo.getFollowType())) {
                    followUp.setFollowTypeName(FollowTypeEnum.getInfoByCode(crmVo.getFollowType()));
                }
                followUpList.add(followUp);
            } else if (ObjectUtil.equal(2L, crmVo.getRecordType())) {
                CrmRecordContactVo linkman = BeanUtil.toBean(crmVo, CrmRecordContactVo.class);
                linkman.setId(crmVo.getId());
                linkman.setFileUrl(crmVo.getFileUrl());
                linkman.setGenderName(ObjectUtil.equal(1L, crmVo.getGender()) ? "男" :
                    ObjectUtil.equal(2L, crmVo.getGender()) ? "女" : "未知");
                linkman.setIsDecisionMakerName(ObjectUtil.equal(1L, crmVo.getIsDecisionMaker()) ? "是" :
                    ObjectUtil.equal(2L, crmVo.getIsDecisionMaker()) ? "否" : "未知");
                linkmanList.add(linkman);
            }
        });

        vo.setFollowUpList(followUpList);
        vo.setLinkmanList(linkmanList);

        transition(List.of(vo), new FaFacrmCustomerBo());
        return vo;
    }

    /**
     * 分页查询客户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户分页列表
     */
    @Override
    public TableDataInfo<FaFacrmCustomerVo> queryPageList(FaFacrmCustomerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FaFacrmCustomer> lqw = buildQueryWrapper(bo);

        if (ObjectUtil.equal(NumberEnum.ONE.getCode(), bo.getFlag())) {
            lqw.isNull(FaFacrmCustomer::getOwnerUserId);
            lqw.eq(FaFacrmCustomer::getCreateUserId, LoginHelper.getLoginUser().getEmployeeid());
        } else if (ObjectUtil.equal(NumberEnum.TWO.getCode(), bo.getFlag())) {
            lqw.eq(FaFacrmCustomer::getOwnerUserId, LoginHelper.getLoginUser().getEmployeeid());
            lqw.eq(FaFacrmCustomer::getIsZhuanhua, NumberEnum.ZERO.getCode());
        } else if (ObjectUtil.equal(NumberEnum.THREE.getCode(), bo.getFlag())) {

        } else if (ObjectUtil.equal(NumberEnum.FOUR.getCode(), bo.getFlag())) {
            lqw.eq(FaFacrmCustomer::getOwnerUserId, LoginHelper.getLoginUser().getEmployeeid());
            lqw.eq(FaFacrmCustomer::getIsZhuanhua, NumberEnum.ONE.getCode());
        }

        Page<FaFacrmCustomerVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<FaFacrmCustomerVo> listre = result.getRecords();

        transition(listre, bo);

        return TableDataInfo.build(result);
    }

    private void transition(List<FaFacrmCustomerVo> listre, FaFacrmCustomerBo bo) {
        Set<Long> createIdSet = new HashSet<>();
        Set<Long> ownerIdSet = new HashSet<>();

        listre.forEach(item -> {
            if (ObjectUtil.isNotEmpty(item.getCreateUserId())) {
                createIdSet.add(item.getCreateUserId());
            }
            if (ObjectUtil.isNotEmpty(item.getOwnerUserId())) {
                ownerIdSet.add(item.getOwnerUserId());
            }
        });

        Map<Long, String> createUserNameMap = sysUserService.queryUserMap(createIdSet);
        Map<Long, String> ownerUserNameMap = sysUserService.queryUserMap(ownerIdSet);

        listre.forEach(item -> {
            if (ObjectUtil.isNotEmpty(item.getLevel())) {
                item.setLevelName(ObjectUtil.equal(Long.valueOf(NumberEnum.ONE.getCode()), item.getLevel()) ? "重点客户" :
                    ObjectUtil.equal(Long.valueOf(NumberEnum.TWO.getCode()), item.getLevel()) ? "优质客户" :
                    ObjectUtil.equal(Long.valueOf(NumberEnum.THREE.getCode()), item.getLevel()) ? "普通客户" : "未知");
            }
            if (ObjectUtil.isNotEmpty(item.getIndustry())) {
                item.setIndustryName(org.dromara.system.enums.IndustryEnum.getInfoByCode(item.getIndustry()));
            }
            if (ObjectUtil.isNotEmpty(item.getSource())) {
                item.setSourceName(org.dromara.system.enums.SourceEnum.getInfoByCode(item.getSource()));
            }
            if (ObjectUtil.isNotEmpty(item.getCreateUserId()) && createUserNameMap.containsKey(item.getCreateUserId())) {
                item.setCreateUserName(createUserNameMap.get(item.getCreateUserId()));
            }
            if (ObjectUtil.isNotEmpty(item.getOwnerUserId()) && ownerUserNameMap.containsKey(item.getOwnerUserId())) {
                item.setOwnerUserName(ownerUserNameMap.get(item.getOwnerUserId()));
            }
            if (ObjectUtil.isNotEmpty(item.getTags())) {
                item.setTagsName(ObjectUtil.equal("1", item.getTags()) ? "贸易企业" : ObjectUtil.equal("2", item.getTags()) ? "服务企业" : "其他");
            }
            if (ObjectUtil.equal(NumberEnum.ONE.getCode(), bo.getFlag())) {
                item.setMobile(DesensitizedUtil.mobilePhone(item.getMobile()));
                item.setTelephone(DesensitizedUtil.mobilePhone(item.getTelephone()));
            }
            if (ObjectUtil.equal(Long.valueOf(NumberEnum.ONE.getCode()), item.getIsZhuanhua())) {
                item.setIsZhuanhuaName("已转换");
            } else if (ObjectUtil.equal(Long.valueOf(NumberEnum.ZERO.getCode()), item.getIsZhuanhua())) {
                item.setIsZhuanhuaName("未转化");
            }
        });
    }

    /**
     * 查询符合条件的客户列表
     *
     * @param bo 查询条件
     * @return 客户列表
     */
    @Override
    public List<FaFacrmCustomerImportVo> queryList(FaFacrmCustomerBo bo) {
        LambdaQueryWrapper<FaFacrmCustomer> lqw = buildQueryWrapper(bo);
        List<FaFacrmCustomerVo> voList = baseMapper.selectVoList(lqw);

        transition(voList, bo);

        return BeanUtil.copyToList(voList, FaFacrmCustomerImportVo.class);
    }

    private LambdaQueryWrapper<FaFacrmCustomer> buildQueryWrapper(FaFacrmCustomerBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FaFacrmCustomer> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, FaFacrmCustomer::getId, bo.getId());
        lqw.like(StringUtils.isNotBlank(bo.getName()), FaFacrmCustomer::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), FaFacrmCustomer::getMobile, bo.getMobile());
        lqw.eq(StringUtils.isNotBlank(bo.getTelephone()), FaFacrmCustomer::getTelephone, bo.getTelephone());
        lqw.eq(bo.getDealStatus() != null, FaFacrmCustomer::getDealStatus, bo.getDealStatus());
        lqw.eq(bo.getDealTime() != null, FaFacrmCustomer::getDealTime, bo.getDealTime());
        lqw.eq(bo.getIsLock() != null, FaFacrmCustomer::getIsLock, bo.getIsLock());
        lqw.eq(bo.getLevel() != null, FaFacrmCustomer::getLevel, bo.getLevel());
        lqw.eq(bo.getIndustry() != null, FaFacrmCustomer::getIndustry, bo.getIndustry());
        lqw.eq(StringUtils.isNotBlank(bo.getTags()), FaFacrmCustomer::getTags, bo.getTags());
        lqw.eq(bo.getSource() != null, FaFacrmCustomer::getSource, bo.getSource());
        lqw.eq(StringUtils.isNotBlank(bo.getWebsite()), FaFacrmCustomer::getWebsite, bo.getWebsite());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), FaFacrmCustomer::getRemark, bo.getRemark());
        lqw.eq(bo.getCreateUserId() != null, FaFacrmCustomer::getCreateUserId, bo.getCreateUserId());
        lqw.eq(bo.getOwnerUserId() != null, FaFacrmCustomer::getOwnerUserId, bo.getOwnerUserId());
        lqw.eq(bo.getUserId() != null, FaFacrmCustomer::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getRoUserId()), FaFacrmCustomer::getRoUserId, bo.getRoUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getRwUserId()), FaFacrmCustomer::getRwUserId, bo.getRwUserId());
        lqw.eq(bo.getProvince() != null, FaFacrmCustomer::getProvince, bo.getProvince());
        lqw.eq(bo.getCity() != null, FaFacrmCustomer::getCity, bo.getCity());
        lqw.eq(bo.getArea() != null, FaFacrmCustomer::getArea, bo.getArea());
        lqw.eq(StringUtils.isNotBlank(bo.getDetailAddress()), FaFacrmCustomer::getDetailAddress, bo.getDetailAddress());
        lqw.eq(bo.getLng() != null, FaFacrmCustomer::getLng, bo.getLng());
        lqw.eq(bo.getLat() != null, FaFacrmCustomer::getLat, bo.getLat());
        lqw.eq(bo.getNextTime() != null, FaFacrmCustomer::getNextTime, bo.getNextTime());
        lqw.eq(bo.getFollowTime() != null, FaFacrmCustomer::getFollowTime, bo.getFollowTime());
        lqw.eq(bo.getCreateTime() != null, FaFacrmCustomer::getCreateTime, bo.getCreateTime());
        lqw.eq(bo.getUpdateTime() != null, FaFacrmCustomer::getUpdateTime, bo.getUpdateTime());
        lqw.eq(bo.getCollectTime() != null, FaFacrmCustomer::getCollectTime, bo.getCollectTime());
        lqw.eq(StringUtils.isNotBlank(bo.getWeixin()), FaFacrmCustomer::getWeixin, bo.getWeixin());
        lqw.eq(bo.getQq() != null, FaFacrmCustomer::getQq, bo.getQq());
        lqw.eq(bo.getIsZhuanhua() != null, FaFacrmCustomer::getIsZhuanhua, bo.getIsZhuanhua());

        if (ObjectUtil.isNotEmpty(params.get("begincreateTime")) && ObjectUtil.isNotEmpty(params.get("endcreateTime"))) {
            lqw.between(FaFacrmCustomer::getCreateTime, params.get("begincreateTime"), params.get("endcreateTime"));
        }

        lqw.isNull(FaFacrmCustomer::getDeleteTime);
        lqw.orderByDesc(FaFacrmCustomer::getCreateTime);
        return lqw;
    }

    /**
     * 新增客户
     *
     * @param bo 客户
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(FaFacrmCustomerBo bo) {
        FaFacrmCustomer add = MapstructUtils.convert(bo, FaFacrmCustomer.class);
        validEntityBeforeSave(add);
        add.setOwnerUserId(LoginHelper.getLoginUser().getEmployeeid());
        add.setCreateTime(new Date());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改客户
     *
     * @param bo 客户
     * @return 是否修改成功
     */
    @Override
    public void updateByBo(FaFacrmCustomerBo bo) {
        FaFacrmCustomer faFacrmCustomer = BeanUtil.toBean(bo, FaFacrmCustomer.class);
        faFacrmCustomer.setUpdateTime(new Date());
        baseMapper.updateById(faFacrmCustomer);

//        List<CrmRecordContact> itemList = BeanUtil.copyToList(bo.getBoList(), CrmRecordContact.class);
//
//        // 查询数据库中已有数据
//        List<CrmRecordContactVo> itemVoList = crmRecordContactMapper.selectVoList(
//            Wrappers.<CrmRecordContact>lambdaQuery()
//                .eq(CrmRecordContact::getRelationId, faFacrmCustomer.getId())
//        );
//
//        List<Long> dbIds = itemVoList.stream()
//            .map(CrmRecordContactVo::getId)
//            .filter(Objects::nonNull)
//            .toList();
//
//        List<Long> frontIds = itemList.stream()
//            .map(CrmRecordContact::getId)
//            .filter(Objects::nonNull)
//            .toList();
//
//        // 需要删除的
//        List<Long> deleteIds = dbIds.stream()
//            .filter(id -> !frontIds.contains(id))
//            .toList();
//
//        if (!deleteIds.isEmpty()) {
//            crmRecordContactMapper.deleteByIds(deleteIds);
//        }
//
//        // 拆分新增与修改列表
//        List<CrmRecordContact> insertList = new ArrayList<>();
//        List<CrmRecordContact> updateList = new ArrayList<>();
//
//        for (CrmRecordContact item : itemList) {
//            if (ObjectUtil.isEmpty(item.getFollowContent())) {
//                throw new BaseException("跟进内容不能为空");
//            }
//            item.setRelationId(String.valueOf(faFacrmCustomer.getId()));
//            if (item.getId() == null) {
//                insertList.add(item);
//            } else {
//                updateList.add(item);
//            }
//        }
//
//        if (!insertList.isEmpty()) {
//            crmRecordContactMapper.insertBatch(insertList);
//        }
//
//        if (!updateList.isEmpty()) {
//            crmRecordContactMapper.updateBatchById(updateList);
//        }
    }



    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(FaFacrmCustomer entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除客户信息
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
        LambdaUpdateWrapper<FaFacrmCustomer> wrapper = new LambdaUpdateWrapper<>();
        wrapper.in(FaFacrmCustomer::getId, ids).set(FaFacrmCustomer::getDeleteTime, new Date());
        boolean update = this.update(null, wrapper);

        LambdaQueryWrapper<CrmRecordContact> wrapper1 = new LambdaQueryWrapper<>();
        wrapper1.in(CrmRecordContact::getRelationId, ids);
        wrapper1.select(CrmRecordContact::getFileUrl);
        List<String> urlList = crmRecordContactMapper.selectList(wrapper1).stream()
            .map(CrmRecordContact::getFileUrl)
            .filter(Objects::nonNull)
            .toList();

        wrapper1.clear();
        wrapper1.in(CrmRecordContact::getRelationId, ids);
        crmRecordContactMapper.delete(wrapper1);

        return update;
    }

    @Override
    public void importData(MultipartFile file, List<Long> createUserIdList, String flag) throws IOException {
        List<FaFacrmCustomerImportVo> importVoList = ExcelUtil.importExcel(file.getInputStream(), FaFacrmCustomerImportVo.class);
        List<FaFacrmCustomer> list = new ArrayList<>();
        Map<String, Long> levelMap = Map.of("重点客户", 1L, "优质客户", 2L, "普通客户", 3L);
        Map<String, String> tagsMap = Map.of("贸易企业", "1", "服务企业", "2");

        for (Long createUserId : createUserIdList) {
            for (FaFacrmCustomerImportVo importVo : importVoList) {
                FaFacrmCustomer bean = BeanUtil.toBean(importVo, FaFacrmCustomer.class);

                if (ObjectUtil.isEmpty(importVo.getLevelName())) {
                    throw new BaseException("客户级别不能为空");
                }
                if (!levelMap.containsKey(importVo.getLevelName())) {
                    throw new BaseException("不包含当前客户级别");
                }
                bean.setLevel(levelMap.get(importVo.getLevelName()));

                if (ObjectUtil.isEmpty(importVo.getIndustryName())) {
                    throw new BaseException("客户行业不能为空");
                }
                if (!IndustryEnum.getInfoList().contains(importVo.getIndustryName())) {
                    throw new BaseException("不包含当前客户行业");
                }
                bean.setIndustry(IndustryEnum.getCodeByInfo(importVo.getIndustryName()));

                if (ObjectUtil.isEmpty(importVo.getSourceName())) {
                    throw new BaseException("客户来源不能为空");
                }
                if (!SourceEnum.getInfoList().contains(importVo.getSourceName())) {
                    throw new BaseException("不包含当前客户来源");
                }
                bean.setSource(SourceEnum.getCodeByInfo(importVo.getSourceName()));

                if (ObjectUtil.isEmpty(importVo.getTagsName())) {
                    throw new BaseException("客户标签不能为空");
                }
                if (!tagsMap.containsKey(importVo.getTagsName())) {
                    throw new BaseException("不包含当前客户标签");
                }
                bean.setTags(tagsMap.get(importVo.getTagsName()));


                bean.setCreateTime(new Date());
                bean.setSource(Long.valueOf(NumberEnum.TWO.getCode()));
                bean.setCreateUserId(createUserId);
                if (ObjectUtil.equal("2", flag)) {
                    bean.setCreateUserId(LoginHelper.getLoginUser().getEmployeeid());
                    bean.setOwnerUserId(createUserId);
                    bean.setCollectTime(new Date());
                }

                list.add(bean);
            }
        }

        baseMapper.insertBatch(list);
    }


    @Override
    public boolean draw(List<Long> ids) {
        List<FaFacrmCustomer> list = new ArrayList<>();

        ids.forEach(id -> {
            FaFacrmCustomer faFacrmCustomer = new FaFacrmCustomer();
            faFacrmCustomer.setId(id);
            faFacrmCustomer.setUpdateTime(new Date());
            faFacrmCustomer.setCollectTime(new Date());
            faFacrmCustomer.setOwnerUserId(LoginHelper.getLoginUser().getEmployeeid());
            list.add(faFacrmCustomer);
        });

        return baseMapper.updateBatchById(list);
    }

    @Override
    public boolean transfer(TransferBo bo) {
        if (CollectionUtils.isEmpty(bo.getIds())) {
            throw new BaseException("请选择要转移的客户");
        }
        if (ObjectUtil.isEmpty(bo.getTransferUserId())) {
            throw new BaseException("请选择要指定的用户");
        }

        List<FaFacrmCustomer> list = new ArrayList<>();
        bo.getIds().forEach(id -> {
            FaFacrmCustomer faFacrmCustomer = new FaFacrmCustomer();
            faFacrmCustomer.setId(id);
            faFacrmCustomer.setUpdateTime(new Date());
            if (ObjectUtil.equal(1L, bo.getFlag())) {
                faFacrmCustomer.setCreateUserId(bo.getTransferUserId());
            } else if (ObjectUtil.equal(2L, bo.getFlag())) {
                faFacrmCustomer.setOwnerUserId(bo.getTransferUserId());
            }
            list.add(faFacrmCustomer);
        });

        return baseMapper.updateBatchById(list);
    }

    @Override
    public boolean highSeas(List<Long> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            throw new BaseException("请选择要转移的客户");
        }

        ids.forEach(id -> {
            LambdaUpdateWrapper<FaFacrmCustomer> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(FaFacrmCustomer::getId, id);
            updateWrapper.set(FaFacrmCustomer::getUpdateTime, new Date());
            updateWrapper.set(FaFacrmCustomer::getOwnerUserId, null);
            updateWrapper.set(FaFacrmCustomer::getCreateUserId, LoginHelper.getLoginUser().getEmployeeid());
            baseMapper.update(null, updateWrapper);
        });

        return true;
    }

    @Override
    public boolean conversion(List<Long> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            throw new BaseException("请选择要转化的客户");
        }

        List<FaFacrmCustomer> list = new ArrayList<>();
        ids.forEach(id -> {
            FaFacrmCustomer faFacrmCustomer = new FaFacrmCustomer();
            faFacrmCustomer.setId(id);
            faFacrmCustomer.setUpdateTime(new Date());
            faFacrmCustomer.setIsZhuanhua(1L);
            list.add(faFacrmCustomer);
        });

        return baseMapper.updateBatchById(list);
    }

    /**
     * 根据userid 合作方id查询信息
     * @param userid
     * @return
     */
    @Override
    public FaFacrmCustomerVo queryByUserid(Long userid) {
        LambdaQueryWrapper<FaFacrmCustomer> lqw = Wrappers.lambdaQuery(FaFacrmCustomer.class);
        lqw.eq(FaFacrmCustomer::getUserId, userid);
        FaFacrmCustomerVo faFacrmCustomerVo = baseMapper.selectVoOne(lqw);
        if (ObjectUtil.isNotEmpty(faFacrmCustomerVo)){
            return queryById(faFacrmCustomerVo.getId());
        }else{
            return null;
        }

    }
}
