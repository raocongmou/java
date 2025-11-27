package com.project.etp.hongye.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.etp.hongye.entity.BtApplyOrderEntity;
import com.project.etp.hongye.entity.BtApplyUserEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.service.impl.BtApplyOrderServiceImpl;
import com.project.etp.hongye.service.impl.BtApplyUserServiceImpl;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.util.StringUtil;
import com.project.etp.hongye.vo.BusinessTripDetailVo;
import com.project.etp.hongye.vo.BusinessTripVo;
import com.project.etp.hongye.vo.qo.list.BusinessTripListQo;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:16
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class BusinessTripService {

    private final BtApplyOrderServiceImpl btApplyOrderServiceImpl;
    private final BtApplyUserServiceImpl btApplyUserServiceImpl;

    public BusinessTripService(BtApplyOrderServiceImpl btApplyOrderServiceImpl,
                               BtApplyUserServiceImpl btApplyUserServiceImpl) {
        this.btApplyOrderServiceImpl = btApplyOrderServiceImpl;
        this.btApplyUserServiceImpl = btApplyUserServiceImpl;
    }

    public AjaxResult<List<BusinessTripVo>> list(BusinessTripListQo listQo) {
        Page<BtApplyOrderEntity> btApplyOrderEntityPage = btApplyOrderServiceImpl.listPage(listQo);
        List<BtApplyOrderEntity> records = btApplyOrderEntityPage.getRecords();
        if (Objects.isNull(records)) {
            return AjaxResult.success(0, new ArrayList<>());
        }
        List<BusinessTripVo> list = new ArrayList<>();
        for (BtApplyOrderEntity record : records) {
            list.add(enhanceVo(record));
        }
        return AjaxResult.success(btApplyOrderEntityPage.getTotal(), list);
    }

    private BusinessTripVo enhanceVo(BtApplyOrderEntity record) {
        BusinessTripVo vo = BusinessTripVo.getInstance(record);
        vo.setOrgCoName("弘业");
        vo.setOrgCoName("外销部");
        return vo;
    }

    public AjaxResult<String> save(BusinessTripDetailVo businessTripDetailVo) {
        BtApplyOrderEntity btApplyOrderEntity = BusinessTripDetailVo.convertEntity(businessTripDetailVo);
        String docNo = btApplyOrderEntity.getDocNo();
        if (StringUtils.isEmpty(docNo)) {
            docNo = generateDocNo(businessTripDetailVo);
            btApplyOrderEntity.setDocNo(docNo);
            btApplyOrderServiceImpl.save(btApplyOrderEntity);
            List<BtApplyUserEntity> tripUsers = businessTripDetailVo.getTripUsers();
            if (!CollectionUtils.isEmpty(tripUsers)) {
                for (BtApplyUserEntity tripUser : tripUsers) {
                    tripUser.setDocNo(docNo);
                    btApplyUserServiceImpl.save(tripUser);
                }
            }
            return AjaxResult.success();
        }
        throw new BusinessException("当前不能修改，只能新增");
    }

    private String generateDocNo(BusinessTripDetailVo businessTripDetailVo) {
        String substring = StringUtil.uuid().substring(0, 11);
        return substring;
    }


}
