package com.project.etp.hongye.service;

import com.project.etp.hongye.entity.EpSubjectItemEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.service.impl.EpSubjectItemServiceImpl;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.util.DateUtil;
import com.project.etp.hongye.util.EpSubjectItemUtil;
import com.project.etp.hongye.vo.vo.EpSubjectItemVo;
import com.project.etp.hongye.vo.vo.EpSubjectVo;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:56
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class EpSubjectItemService {

    private final EpSubjectItemServiceImpl epSubjectItemServiceImpl;

    public EpSubjectItemService(EpSubjectItemServiceImpl epSubjectItemServiceImpl) {
        this.epSubjectItemServiceImpl = epSubjectItemServiceImpl;
    }

    /**
     * 返回所有的科目.
     *
     * @return
     */
    public AjaxResult<List<EpSubjectItemVo>> listTree() {
        List<EpSubjectItemEntity> entities = getAllEpSubjectItems();
        List<EpSubjectItemVo> epSubjectItemVos = EpSubjectItemUtil.convertTree(entities);
        return AjaxResult.success(epSubjectItemVos.size(), epSubjectItemVos);
    }

    private List<EpSubjectItemEntity> getAllEpSubjectItems() {
        return epSubjectItemServiceImpl.list();
    }

    /**
     * 保存
     *
     * @param userNo
     * @param epSubjectVo
     * @return
     */
    public AjaxResult<String> save(String userNo, EpSubjectVo epSubjectVo) {
        checkUser(userNo);
        Long epId = epSubjectVo.getEpId();
        if (Objects.isNull(epId) || epId <= 0) {
            doInsertSubject(epSubjectVo);
            return AjaxResult.success("添加成功!", null);
        }
        throw new BusinessException("修改科目的接口尚未开放!");
    }

    /**
     * 执行报错的逻辑
     *
     * @param epSubjectVo
     */
    private void doInsertSubject(EpSubjectVo epSubjectVo) {
///     校验当前科目编码是否存在
        String subjectNo = epSubjectVo.getSubjectNo();
        EpSubjectItemEntity epSubjectItemEntity = epSubjectItemServiceImpl.selectBySubjectNo(subjectNo);
        if (Objects.nonNull(epSubjectItemEntity)) {
            throw new BusinessException("当前科目编码已经存在!" + subjectNo);
        }
        String parentNo = epSubjectVo.getParentNo();
///     parentNo 是空，认为是一级
        if (StringUtils.isEmpty(parentNo)) {
            epSubjectItemEntity = new EpSubjectItemEntity();
            epSubjectItemEntity.setParentNo("");
            epSubjectItemEntity.setSubjectLevel(1);
            epSubjectItemEntity.setEnableFlag(1);
            epSubjectItemEntity.setCreator("");
            epSubjectItemEntity.setFullName(epSubjectVo.getSubjectName());
            epSubjectItemEntity.setSubjectNo(subjectNo);
            epSubjectItemEntity.setSubjectName(epSubjectVo.getSubjectName());
            epSubjectItemEntity.setSubjectNo1(subjectNo);
            epSubjectItemEntity.setSubjectName1(epSubjectVo.getSubjectName());
            epSubjectItemEntity.setCreateDate(DateUtil.now());
            epSubjectItemServiceImpl.save(epSubjectItemEntity);
            return;
        }
////    认为是非一级的
        EpSubjectItemEntity parentSubjectEntity = epSubjectItemServiceImpl.selectBySubjectNo(parentNo);
        if (Objects.isNull(parentSubjectEntity)) {
            throw new BusinessException("当前科目的上级编码不存在! 没有对应的记录 -" + parentNo);
        }
        epSubjectItemEntity = new EpSubjectItemEntity();
        epSubjectItemEntity.setSubjectNo(subjectNo);
        epSubjectItemEntity.setSubjectName(epSubjectVo.getSubjectName());
        epSubjectItemEntity.setParentNo(parentNo);
        epSubjectItemEntity.setSubjectLevel(parentSubjectEntity.getSubjectLevel() + 1);
        epSubjectItemEntity.setFullName(parentSubjectEntity.getFullName() + "-" + epSubjectVo.getSubjectName());
        epSubjectItemEntity.setSubjectNo1(parentSubjectEntity.getSubjectNo1());
        epSubjectItemEntity.setSubjectName1(parentSubjectEntity.getSubjectName1());

        if (parentSubjectEntity.getSubjectLevel() == 1) {
            epSubjectItemEntity.setSubjectNo2(epSubjectVo.getSubjectNo());
            epSubjectItemEntity.setSubjectName2(epSubjectVo.getSubjectName());
        } else if (parentSubjectEntity.getSubjectLevel() == 2) {
            epSubjectItemEntity.setSubjectNo2(parentSubjectEntity.getSubjectNo2());
            epSubjectItemEntity.setSubjectName2(parentSubjectEntity.getSubjectName2());
            epSubjectItemEntity.setSubjectNo3(epSubjectVo.getSubjectNo());
            epSubjectItemEntity.setSubjectName3(epSubjectVo.getSubjectName());
        } else if (parentSubjectEntity.getSubjectLevel() == 3) {
            epSubjectItemEntity.setSubjectNo2(parentSubjectEntity.getSubjectNo2());
            epSubjectItemEntity.setSubjectName2(parentSubjectEntity.getSubjectName2());
            epSubjectItemEntity.setSubjectNo3(parentSubjectEntity.getSubjectNo3());
            epSubjectItemEntity.setSubjectName3(parentSubjectEntity.getSubjectName3());
            epSubjectItemEntity.setSubjectNo4(epSubjectVo.getSubjectNo());
            epSubjectItemEntity.setSubjectName4(epSubjectVo.getSubjectNo());
        } else if (parentSubjectEntity.getSubjectLevel() == 4) {
            epSubjectItemEntity.setSubjectNo2(parentSubjectEntity.getSubjectNo2());
            epSubjectItemEntity.setSubjectName2(parentSubjectEntity.getSubjectName2());
            epSubjectItemEntity.setSubjectNo3(parentSubjectEntity.getSubjectNo3());
            epSubjectItemEntity.setSubjectName3(parentSubjectEntity.getSubjectName3());
            epSubjectItemEntity.setSubjectNo4(parentSubjectEntity.getSubjectNo4());
            epSubjectItemEntity.setSubjectName4(parentSubjectEntity.getSubjectName4());
            epSubjectItemEntity.setSubjectNo5(epSubjectVo.getSubjectNo());
            epSubjectItemEntity.setSubjectName5(epSubjectVo.getSubjectName());
        }

        epSubjectItemEntity.setEnableFlag(1);
        epSubjectItemEntity.setCreator("");
        epSubjectItemEntity.setCreateDate(DateUtil.now());
        epSubjectItemServiceImpl.save(epSubjectItemEntity);
    }


    public void checkUser(String userNo) {

    }
}
