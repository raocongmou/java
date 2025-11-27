package com.powerbridge.tscp.filesystem.dao;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.powerbridge.tscp.filesystem.dto.*;
import com.powerbridge.tscp.filesystem.entity.IeSequence;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: IeInlandSale
 * @author: powerbridge@powerbridge.com
 * @Date: 2019年06月31日 11:14:03
 */
public interface IeSequenceMapper extends BaseMapper<IeSequence> {
    /**
     * 自动生成id
     * @param param
     */
    void getNextNumber(@Param(value = "param") Map<String, Object> param);
}
