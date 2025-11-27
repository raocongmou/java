package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeFinancManagements;
import org.dromara.system.domain.vo.IeFinancManagementsVo;

import java.util.HashMap;
import java.util.List;

/**
 * 融资管理主Mapper接口
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Mapper
public interface IeFinancManagementsMapper extends BaseMapperPlus<IeFinancManagements, IeFinancManagementsVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeFinancManagementss
     * @return
    */
    boolean saveBatchCom(List<IeFinancManagements> IeFinancManagementss);


    Page<IeFinancManagementsVo> selectPageVo(@Param(Constants.WRAPPER) Wrapper<IeFinancManagements> queryWrapper, Page<IeFinancManagements> page);

    IeFinancManagementsVo selectVoByPkid(Long pkid);

    HashMap<String, Object> selectVoByPkid1(Long pkid);


    int insertVo(IeFinancManagements vo);


    Integer deleteBoByIds(@Param("list") List<Long> pkids);
}
