package com.powerbridge.tscp.filesystem.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.powerbridge.tscp.filesystem.dto.*;
import com.powerbridge.tscp.filesystem.entity.IeBank;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description: IeInlandSale
 * @author: powerbridge@powerbridge.com
 * @Date: 2019年06月31日 11:14:03
 */
public interface IeBankMapper extends BaseMapper<IeBank>   {
    /**
     * 分页查询
     *
     * @param page 分页
     * @param bankDto
     * @return Page<IeBank>
     */
    List<IeBankDto> queryBankList(Page<IeBankDto> page, IeBankDto bankDto);

    /**
     * 列表
     *
     * @return List<IeBank>
     */
    List<IeBankDto> getBankList();

    /**
     * 查询银行信息
     * @param pkid
     * @return
     * @author
     * @date 2021年5月31日
     */
    IeBankDto getBankInfo(Integer pkid);

    /**
     * 新增个银行
     * @param bank
     */

    void insertBank(IeBank bank) ;
//
    /**
     * 修改银行资料
     * @param bank
     */
    void updateBank(IeBank bank);

    /**
     * 删除银行
     * @param pkid
     */
    void deleteBank(@Param("pkid") Integer pkid);

}

