package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.dromara.system.domain.WebCompany;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 企业信息Mapper接口
 *
 * @author Xsx
 * @date 2025-10-14
 */
@Mapper
public interface WebCompanyMapper extends BaseMapperPlus<WebCompany, WebCompanyVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param WebCompanys
    */
    boolean saveBatchCom(List<WebCompany> WebCompanys);

    WebCompanyVo selectVoByIdEx(Long companyId);
}
