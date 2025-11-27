package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.IeContactBlacklist;
import org.dromara.system.domain.IeFinancManagements;
import org.dromara.system.domain.vo.IeContactBlacklistVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 非实时结汇客户Mapper接口
 *
 * @author Xsx
 * @date 2025-02-05
 */
@Mapper
public interface IeContactBlacklistMapper extends BaseMapperPlus<IeContactBlacklist, IeContactBlacklistVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeContactBlacklists
     * @return
    */
    boolean saveBatchCom(List<IeContactBlacklist> IeContactBlacklists);

    Page<IeContactBlacklistVo> selectPageVo(@Param(Constants.WRAPPER) Wrapper<IeContactBlacklist> queryWrapper, Page<IeContactBlacklist> page);

    List<IeContactBlacklistVo> selectVoList(@Param(Constants.WRAPPER) Wrapper<IeContactBlacklist> queryWrapper);

    IeContactBlacklistVo selectVoByDocid(Long docid);


    Long insertVo(IeContactBlacklist vo);


    Long updateFlag1(@Param("bo") IeContactBlacklist bo);
}
