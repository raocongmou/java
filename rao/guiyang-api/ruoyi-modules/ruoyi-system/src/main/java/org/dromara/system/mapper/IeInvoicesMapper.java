package org.dromara.system.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.DecHead;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.vo.IeContactBlacklistVo;
import org.dromara.system.domain.vo.IeInvoicesVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * 出口单证制作Mapper接口
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Mapper
@DS("kingbase")
public interface IeInvoicesMapper extends BaseMapperPlus<IeInvoices, IeInvoicesVo> {

    List<IeInvoicesVo> getvInvoiceList(@Param("fields") String fields,@Param("whereOr") String whereOr,@Param("page") Page<IeInvoices> page,@Param(Constants.WRAPPER) Wrapper<IeInvoices> queryWrapper);

    String getCMMSNSIGN2Info(@Param("employeeid") Integer employeeid,@Param("invoiceNo") String invoiceNo,@Param("invoiceDate") String invoiceDate);

    DecHead getBoguandan(@Param("invoiceNo") String invoiceNo);

    List<HashMap<String,Object>> pMatchBgd(@Param("param") String param);
    //检查限制国家海关编码
    List<IeContactBlacklistVo> checkXZGJBM(@Param("invoiceDate") Date invoiceDate,@Param("conamejc") String conamejc, @Param("countrynameeList") ArrayList<String> countrynameeList, @Param("hscode") String pdtNo1);


    List<IeContactBlacklistVo> checkXZGJ(@Param("invoiceDate") Date invoiceDate,@Param("countryNameE") String countryNameE);

    List<IeContactBlacklistVo> checkBM(@Param("invoiceDate") Date invoiceDate,@Param("hscode") String pdtNo1);

    Page<VIeInvoicesVo> getInvoList(@Param(Constants.WRAPPER) LambdaQueryWrapper<IeInvoices> lqw,@Param("page") Page<VIeInvoicesVo> page, Long userId);
}
