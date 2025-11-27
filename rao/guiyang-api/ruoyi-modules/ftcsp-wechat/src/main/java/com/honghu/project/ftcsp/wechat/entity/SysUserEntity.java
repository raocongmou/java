package com.honghu.project.ftcsp.wechat.entity;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@DS("master")
@TableName("sys_user")
public class SysUserEntity {
    @TableId("user_id")
    private Long userId;
    @TableField("user_name")
    private String userName;
    @TableField("nick_name")
    private String nickName;
    private String wxOpenId;
    private String wxMpOpenId;

    public SysUserEntity() {
    }

    @Override
    public String toString() {
        return "SysUserEntity{" + "userId=" + userId + ", userName='" + userName + '\'' + ", nickName='" + nickName + '\'' + ", wxOpenId='" + wxOpenId + '\'' + ", wxMpOpenId='" + wxMpOpenId + '\'' + '}';
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getWxOpenId() {
        return wxOpenId;
    }

    public void setWxOpenId(String wxOpenId) {
        this.wxOpenId = wxOpenId;
    }

    public String getWxMpOpenId() {
        return wxMpOpenId;
    }

    public void setWxMpOpenId(String wxMpOpenId) {
        this.wxMpOpenId = wxMpOpenId;
    }
}
