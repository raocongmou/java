package com.project.etp.hongye.util;

import com.project.etp.hongye.entity.EpSubjectItemEntity;
import com.project.etp.hongye.vo.vo.EpSubjectItemVo;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 11:06
 * @Description: TODO
 * @Version 1.0
 ***/
public class EpSubjectItemUtil {

    public static List<EpSubjectItemVo> convertTree(List<EpSubjectItemEntity> itemEntities) {
        if (CollectionUtils.isEmpty(itemEntities)) {
            return new ArrayList<>();
        }
        List<EpSubjectItemVo> listVo = new ArrayList<>();
        for (EpSubjectItemEntity itemEntity : itemEntities) {
            listVo.add(convertItemVo(itemEntity));
        }
        List<EpSubjectItemVo> rootSubjectItems = listVo.stream().
                filter(item -> item.getParentNo().equals(""))
                .collect(Collectors.toList());

        Map<String, List<EpSubjectItemVo>> baseMap = listVo.stream().
                collect(Collectors.groupingBy(EpSubjectItemVo::getParentNo));
        recursionFnTree(rootSubjectItems, baseMap);
        return rootSubjectItems;
    }

    private static void recursionFnTree(List<EpSubjectItemVo> rootSubjectItems,
                                        Map<String, List<EpSubjectItemVo>> baseMap) {
        for (EpSubjectItemVo rootMenuTree : rootSubjectItems) {
            List<EpSubjectItemVo> childList = baseMap.get(rootMenuTree.getSubjectNo());
            rootMenuTree.setItems(childList);
            if (!CollectionUtils.isEmpty(childList)) {
                recursionFnTree(childList, baseMap);
            }
        }
    }

    public static EpSubjectItemVo convertItemVo(EpSubjectItemEntity itemEntity) {
        if (itemEntity == null) {
            return null;
        }
        EpSubjectItemVo epSubjectItemVo = new EpSubjectItemVo();
        epSubjectItemVo.setEpId(itemEntity.getEpId());
        epSubjectItemVo.setSubjectNo(itemEntity.getSubjectNo());
        epSubjectItemVo.setSubjectName(itemEntity.getSubjectName());
        epSubjectItemVo.setParentNo(itemEntity.getParentNo());
        epSubjectItemVo.setSubjectLevel(itemEntity.getSubjectLevel());
        epSubjectItemVo.setFullName(itemEntity.getFullName());
        epSubjectItemVo.setSubjectNo1(itemEntity.getSubjectNo1());
        epSubjectItemVo.setSubjectName1(itemEntity.getSubjectName1());
        epSubjectItemVo.setSubjectNo2(itemEntity.getSubjectNo2());
        epSubjectItemVo.setSubjectName2(itemEntity.getSubjectName2());
        epSubjectItemVo.setSubjectNo3(itemEntity.getSubjectNo3());
        epSubjectItemVo.setSubjectName3(itemEntity.getSubjectName3());
        epSubjectItemVo.setSubjectNo4(itemEntity.getSubjectNo4());
        epSubjectItemVo.setSubjectName4(itemEntity.getSubjectName4());
        epSubjectItemVo.setSubjectNo5(itemEntity.getSubjectNo5());
        epSubjectItemVo.setSubjectName5(itemEntity.getSubjectName5());
        epSubjectItemVo.setEnableFlag(itemEntity.getEnableFlag());
        epSubjectItemVo.setRemark(itemEntity.getRemark());
        epSubjectItemVo.setCreator(itemEntity.getCreator());
        epSubjectItemVo.setCreateDate(DateUtil.format(itemEntity.getCreateDate(), DateUtil.DateFormat.DATE_TIME));
        return epSubjectItemVo;
    }
}
