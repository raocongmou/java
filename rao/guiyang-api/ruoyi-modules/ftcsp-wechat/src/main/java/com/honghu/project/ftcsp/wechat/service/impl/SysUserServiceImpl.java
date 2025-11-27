package com.honghu.project.ftcsp.wechat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.honghu.project.ftcsp.wechat.entity.SysUserEntity;
import com.honghu.project.ftcsp.wechat.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUserEntity> {

    public SysUserEntity selectByUserName(String uaaUserNo) {
        QueryWrapper<SysUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", uaaUserNo);
        return getOne(queryWrapper);
    }

    public List<SysUserEntity> selectByWxOpenId(String userOpenId) {
        QueryWrapper<SysUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("wxOpenId", userOpenId);
        return list(queryWrapper);
    }

    public void updateWxOpenId(SysUserEntity sysUserEntity) {
        UpdateWrapper<SysUserEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("user_name", sysUserEntity.getUserName())
            .eq("user_id", sysUserEntity.getUserId())
            .set("wxOpenId", sysUserEntity.getWxOpenId());
        update(updateWrapper);
    }

    public void updateWxMpOpenId(SysUserEntity sysUserEntity) {
        UpdateWrapper<SysUserEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("user_name", sysUserEntity.getUserName())
            .eq("user_id", sysUserEntity.getUserId())
            .set("wxMpOpenId", sysUserEntity.getWxMpOpenId());
        update(updateWrapper);
    }
}
