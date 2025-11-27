package org.dromara.system.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.IeCustomers;
import org.dromara.system.domain.bo.IeCustomersBo;
import org.dromara.system.domain.vo.IeCustomersVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;

import java.util.List;

/**
 * 境外客户信息Mapper接口
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Mapper
public interface IeCustomersMapper extends BaseMapperPlus<IeCustomers, IeCustomersVo> {
    /**
     * 批量插入，针对sqlserver无法批量插入问题
     *
     * @param IeCustomerss
     * @return
     */
    boolean saveBatchCom(List<IeCustomers> IeCustomerss);

    IeInvcontactinfoVo queryLastinfo(@Param("abbreviation") String abbreviation);


    Page<IeCustomersVo> selectIeCustomersVoPage(Page<Object> build, IeCustomersBo bo);

    IeCustomersVo selectIeCustomersVoById(String custno);
}
