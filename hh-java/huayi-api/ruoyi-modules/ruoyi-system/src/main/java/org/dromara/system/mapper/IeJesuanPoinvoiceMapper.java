package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.IeJesuanPoinvoice;
import org.dromara.system.domain.vo.IeJesuanPoinvoiceVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 结算单开票信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Mapper
public interface IeJesuanPoinvoiceMapper extends BaseMapperPlus<IeJesuanPoinvoice, IeJesuanPoinvoiceVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param IeJesuanPoinvoices
     * @return
    */
    boolean saveBatchCom(List<IeJesuanPoinvoice> IeJesuanPoinvoices);
}
