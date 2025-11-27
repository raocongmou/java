package com.project.etp.hongye.service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 14:02
 * @Description: TODO
 * @Version 1.0
 ***/
public abstract class MapperService<M extends BaseMapper<T>, T> extends ServiceImpl<M, T>
        implements IService<T> {
}
