package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.IeJesuanSet;
import org.dromara.system.domain.IeJiesuanS;
import org.dromara.system.domain.vo.IeJesuanSetVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.HashMap;
import java.util.List;

/**
 * 出口结算单收汇信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Mapper
public interface IeJesuanSetMapper extends BaseMapperPlus<IeJesuanSet, IeJesuanSetVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeJesuanSets
     * @return
    */
    boolean saveBatchCom(List<IeJesuanSet> IeJesuanSets);

    Page<HashMap<String, Object>> getShsdlist(@Param("ieInvoices") IeInvoices ieInvoices,@Param("page") Page<HashMap<String, Object>> page,@Param(Constants.WRAPPER) QueryWrapper<Object> qw);

    HashMap<String, Object> fGetSettleamount(String pkid);

    Double sumsrmbamount(@Param("pkid") Long pkid);

    Double sumsrmbamountForAudit(@Param("pkid") Long pkid);
}
