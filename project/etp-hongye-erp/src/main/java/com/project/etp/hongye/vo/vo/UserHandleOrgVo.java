package com.project.etp.hongye.vo.vo;

import com.project.etp.hongye.entity.UserHandleOrgEntity;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/22 14:24
 * @Description: TODO
 * @Version 1.0
 ***/
public class UserHandleOrgVo {
    /**
     * 平台公司编码
     */
    private String orgNo;
    /**
     * 平台公司全称
     */
    private String orgName;
    /**
     * 平台公司简称
     */
    private String orgNameAbbr;


    private List<UserHandleDeptVo> deptVos;

    public static List<UserHandleOrgVo> convertList(List<UserHandleOrgEntity> userHandleOrg) {
        if (CollectionUtils.isEmpty(userHandleOrg)) {
            return null;
        }
        Map<String, List<UserHandleOrgEntity>> collect =
                userHandleOrg.stream().collect(Collectors.groupingBy(UserHandleOrgEntity::getOrgNo));
        List<UserHandleOrgVo> voList = new ArrayList<>();
        for (String orgNo : collect.keySet()) {
            voList.add(UserHandleOrgVo.injectEntities(collect.get(orgNo)));
        }
        return voList;

    }

    private static UserHandleOrgVo injectEntities(List<UserHandleOrgEntity> userHandleOrgEntities) {
        UserHandleOrgVo vo = new UserHandleOrgVo();
        vo.setOrgNo(userHandleOrgEntities.get(0).getOrgNo());
        vo.setOrgName(userHandleOrgEntities.get(0).getOrgName());
        vo.setOrgNameAbbr(userHandleOrgEntities.get(0).getOrgNameAbbr());
        List<UserHandleDeptVo> deptVoList = new ArrayList<>();
        for (UserHandleOrgEntity userHandleOrgEntity : userHandleOrgEntities) {
            UserHandleDeptVo dept = new UserHandleDeptVo();
            dept.setDeptName(userHandleOrgEntity.getDeptName());
            dept.setDeptNo(userHandleOrgEntity.getDeptNo());
            deptVoList.add(dept);
        }
        vo.setDeptVos(deptVoList);
        return vo;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgNameAbbr() {
        return orgNameAbbr;
    }

    public void setOrgNameAbbr(String orgNameAbbr) {
        this.orgNameAbbr = orgNameAbbr;
    }

    public List<UserHandleDeptVo> getDeptVos() {
        return deptVos;
    }

    public void setDeptVos(List<UserHandleDeptVo> deptVos) {
        this.deptVos = deptVos;
    }

    public UserHandleOrgVo() {
    }

    @Override
    public String toString() {
        return "UserHandleOrgVo{" +
                "orgNo='" + orgNo + '\'' +
                ", orgName='" + orgName + '\'' +
                ", orgNameAbbr='" + orgNameAbbr + '\'' +
                ", deptVos=" + deptVos +
                '}';
    }

    public static class UserHandleDeptVo {
        /**
         * 部门编号
         */
        private String deptNo;
        /**
         * 部门名称
         */
        private String deptName;


        public UserHandleDeptVo() {
        }


        @Override
        public String toString() {
            return "UserHandleDeptVo{" +
                    "deptNo='" + deptNo + '\'' +
                    ", deptName='" + deptName + '\'' +
                    '}';
        }

        public String getDeptNo() {
            return deptNo;
        }

        public void setDeptNo(String deptNo) {
            this.deptNo = deptNo;
        }

        public String getDeptName() {
            return deptName;
        }

        public void setDeptName(String deptName) {
            this.deptName = deptName;
        }
    }


}
