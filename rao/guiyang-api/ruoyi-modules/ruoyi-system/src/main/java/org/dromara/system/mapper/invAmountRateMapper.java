package org.dromara.system.mapper;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.InvAmountRate;
import org.dromara.system.domain.vo.InvAmountRateVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 货物资金比Mapper接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Mapper
public interface invAmountRateMapper extends BaseMapperPlus<InvAmountRate, InvAmountRateVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param InvAmountRates
     * @return
    */
    boolean saveBatchCom(List<InvAmountRate> InvAmountRates);


    Page<JSONObject> queryYewu(String startdate, String enddate, Long deptid, Long employeeid, @Param("page") Page<Object> build);

    Page<JSONObject> queryKehu(String startdate, String enddate, Long employeeid, Long empid,@Param("page") Page<Object> build);
}
