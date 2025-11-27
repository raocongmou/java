package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.system.domain.CrmRecordContact;
import org.dromara.system.domain.bo.CrmRecordContactBo;
import org.dromara.system.domain.vo.CrmRecordContactVo;
import org.dromara.system.enums.FollowTypeEnum;
import org.dromara.system.mapper.CrmRecordContactMapper;
import org.dromara.system.service.ICrmRecordContactService;
import org.dromara.system.service.ISysUserService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 跟进记录Service业务层处理
 *
 * @author LionLi
 * @date 2025-08-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class CrmRecordContactServiceImpl extends ServiceImpl<CrmRecordContactMapper, CrmRecordContact> implements ICrmRecordContactService {

    private final CrmRecordContactMapper baseMapper;
    private final ISysUserService sysUserService;
    private final CrmRecordContactMapper crmRecordContactMapper;
    @DubboReference
    private RemoteFileService remoteFileService;

    /**
     * 查询跟进记录
     *
     * @param id 主键
     * @return 跟进记录
     */
    @Override
    public CrmRecordContactVo queryById(Long id){
        LambdaQueryWrapper<CrmRecordContact> lqw = Wrappers.lambdaQuery();
        LambdaQueryWrapper<CrmRecordContact> wrapper = lqw.eq(CrmRecordContact::getId, id);

        return baseMapper.selectVoOne(wrapper);
    }

    /**
     * 分页查询跟进记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 跟进记录分页列表
     */
    @Override
    public TableDataInfo<CrmRecordContactVo> queryPageList(CrmRecordContactBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CrmRecordContact> lqw = buildQueryWrapper(bo);
        Page<CrmRecordContactVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<CrmRecordContactVo> listre = result.getRecords();
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的跟进记录列表
     *
     * @param bo 查询条件
     * @return 跟进记录列表
     */
    @Override
    public List<CrmRecordContactVo> queryList(CrmRecordContactBo bo) {
        LambdaQueryWrapper<CrmRecordContact> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CrmRecordContact> buildQueryWrapper(CrmRecordContactBo bo) {
        LambdaQueryWrapper<CrmRecordContact> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, CrmRecordContact::getId, bo.getId());
        lqw.eq(bo.getRecordType() != null, CrmRecordContact::getRecordType, bo.getRecordType());
        lqw.eq(StringUtils.isNotBlank(bo.getFollowContent()), CrmRecordContact::getFollowContent, bo.getFollowContent());
        lqw.eq(StringUtils.isNotBlank(bo.getCreator()), CrmRecordContact::getCreator, bo.getCreator());
        lqw.eq(bo.getNextFollowTime() != null, CrmRecordContact::getNextFollowTime, bo.getNextFollowTime());
        lqw.eq(StringUtils.isNotBlank(bo.getFollowType()), CrmRecordContact::getFollowType, bo.getFollowType());
        lqw.like(StringUtils.isNotBlank(bo.getContactName()), CrmRecordContact::getContactName, bo.getContactName());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), CrmRecordContact::getMobile, bo.getMobile());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), CrmRecordContact::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), CrmRecordContact::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getWechat()), CrmRecordContact::getWechat, bo.getWechat());
        lqw.eq(StringUtils.isNotBlank(bo.getPosition()), CrmRecordContact::getPosition, bo.getPosition());
        lqw.eq(bo.getGender() != null, CrmRecordContact::getGender, bo.getGender());
        lqw.eq(bo.getIsDecisionMaker() != null, CrmRecordContact::getIsDecisionMaker, bo.getIsDecisionMaker());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), CrmRecordContact::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), CrmRecordContact::getRemark, bo.getRemark());
        return lqw;
    }

    /**
     * 新增跟进记录
     *
     * @param bo 跟进记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CrmRecordContactBo bo) {
        CrmRecordContact add = MapstructUtils.convert(bo, CrmRecordContact.class);
        validEntityBeforeSave(add);
        add.setCreator(String.valueOf(LoginHelper.getLoginUser().getEmployeeid()));
        add.setCreateTime(new Date());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改跟进记录
     *
     * @param bo 跟进记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CrmRecordContactBo bo) {
        CrmRecordContact update = MapstructUtils.convert(bo, CrmRecordContact.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CrmRecordContact entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除跟进记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public void deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        LambdaQueryWrapper<CrmRecordContact> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(CrmRecordContact::getId, ids);
        List<CrmRecordContactVo> list = baseMapper.selectVoList(wrapper);
        List<String> fileUrlList = list.stream()
            .map(CrmRecordContactVo::getFileUrl)
            .filter(Objects::nonNull)
            .distinct()
            .toList();

        if (CollectionUtils.isNotEmpty(fileUrlList)) {
            remoteFileService.deleteFileDetails(fileUrlList);
        }

        baseMapper.deleteByIds(ids);
    }

    @Override
    public List<CrmRecordContactVo> getItem(Long id, Long recordType) {
        LambdaQueryWrapper<CrmRecordContact> wrapper1 = Wrappers.lambdaQuery();
        wrapper1.eq(CrmRecordContact::getRelationId, id);
        wrapper1.eq(CrmRecordContact::getRecordType, recordType);
        List<CrmRecordContactVo> crmVoList = crmRecordContactMapper.selectVoList(wrapper1);

        Set<Long> creatorSet = crmVoList.stream().map(CrmRecordContactVo::getCreator).filter(Objects::nonNull).map(Long::valueOf).collect(Collectors.toSet());
        Map<Long, String> creatorMap = sysUserService.queryUserMap(creatorSet);

        List<CrmRecordContactVo> list = new ArrayList<>();
        crmVoList.forEach(crmVo -> {
            if (ObjectUtil.equal(1L, recordType)) {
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
                list.add(followUp);
            } else if (ObjectUtil.equal(2L, crmVo.getRecordType())) {
                CrmRecordContactVo linkman = BeanUtil.toBean(crmVo, CrmRecordContactVo.class);
                linkman.setId(crmVo.getId());
                linkman.setFileUrl(crmVo.getFileUrl());
                linkman.setGenderName(ObjectUtil.equal(1L, crmVo.getGender()) ? "男" :
                    ObjectUtil.equal(2L, crmVo.getGender()) ? "女" : "未知");
                linkman.setIsDecisionMakerName(ObjectUtil.equal(1L, crmVo.getIsDecisionMaker()) ? "是" :
                    ObjectUtil.equal(2L, crmVo.getIsDecisionMaker()) ? "否" : "未知");
                list.add(linkman);
            }
        });

        return list;
    }
}
