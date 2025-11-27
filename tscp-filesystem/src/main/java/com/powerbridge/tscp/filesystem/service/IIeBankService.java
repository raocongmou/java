
package com.powerbridge.tscp.filesystem.service;

import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.IService;
import com.powerbridge.tscp.filesystem.dto.IeBankDto;
import com.powerbridge.tscp.filesystem.entity.IeBank;
import com.powerbridge.tscp.filesystem.exception.BusinessException;

import java.util.List;

/**
 * @Description: IeBank服务层
 * @author: powerbridge@powerbridge.com
 * @Date: 2022年05月31日
 */
public interface IIeBankService extends IService<IeBank>  {
    /**
     * 分页查询
     *
     * @param page 分页
     * @param bankDto
     * @return Page<CcpOptUser>
     */
    Page<IeBankDto> queryBankList(Page<IeBankDto> page, IeBankDto bankDto);

    /**
     * 列表
     *
     */
    List<IeBankDto> getBankList();

    /**
     * 批量删除
     * @param seqNoByList 主键集合
     * @return
     */
    boolean deleteBySeqNoList(List<String> seqNoByList) throws BusinessException;

    /**
     * 根据单据编号 判断单据是否存在
     * @param seqNo
     * @return
     */
    boolean isExistBsc(String seqNo);

    /**
     * 删除
     * @param pkid
     */
    void deleteBank(Integer pkid) throws BusinessException;

    /**
     * 管理 - 添加
     * @param bankDto
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2019年7月15日 下午1:48:42
     */
    IeBankDto insertBank( IeBankDto bankDto) throws BusinessException;

    /**
     * 管理- 修改
     * @param bankDto
     * @return
     * @throws BusinessException
     * @author SUNWENHAO
     * @date 2019年7月29日 下午1:41:16
     */
    IeBankDto updateBank( IeBankDto bankDto) throws BusinessException;

    /**
     * 获取详情
     * @param pkid
     * @return
     * @author SUNWENHAO
     * @throws BusinessException
     * @date 2019年7月29日 下午2:03:29
     */
    IeBankDto getBankInfo(Integer pkid) throws BusinessException;


}
