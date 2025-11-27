package org.dromara.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.mapping.StatementType;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.BankRemittanceRec;
import org.dromara.system.domain.bo.BankRemittanceRecGenBo;
import org.dromara.system.domain.vo.BankRemittanceRecVo;

import java.util.Map;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author Xsx
 * @date 2025-02-06
 */
@Mapper
public interface BankRemittanceRecMapper extends BaseMapperPlus<BankRemittanceRec, BankRemittanceRecVo> {

    @Options(statementType = StatementType.CALLABLE)
    @Select({
        "exec p_generate_cbs_settle #{BNKFLW}, #{rmbRate}, #{usdRate}, #{empId}"
    })
    Map<String, Object> gen(Map<String, Object> paramMap);

}
