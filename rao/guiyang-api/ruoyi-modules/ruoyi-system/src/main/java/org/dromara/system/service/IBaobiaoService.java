package org.dromara.system.service;

import cn.hutool.core.lang.Dict;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.vo.baobiao.*;

public interface IBaobiaoService {
    TableDataInfo<SettleDeptEmpVO> getSettleDeptEmpList(Dict bo, PageQuery pageQuery);

    TableDataInfo<StatSettleDeptVo> getStatSettleDept(Dict bo, PageQuery pageQuery);

    TableDataInfo<InvDeptEmpVo> getInvDeptEmp(Dict bo, PageQuery pageQuery);

    TableDataInfo<DecDeptVo> getDecDept(Dict bo, PageQuery pageQuery);

    TableDataInfo<BaobiaoCountryVo> getBaobiaoCountry(Dict bo, PageQuery pageQuery);

    TableDataInfo<BaobiaoPdtVo> getBaobiaoPdt(Dict bo, PageQuery pageQuery);

    TableDataInfo<InvCompareVo> getInvCompare(Dict bo, PageQuery pageQuery);

    TableDataInfo<BaobiaoInvvipVo> getBaobiaoInvvip(Dict bo, PageQuery pageQuery);

    TableDataInfo<ConsignerInvVo> getConsignerInv(Dict bo, PageQuery pageQuery);

    TableDataInfo<ConsignerInvDetailVo> getConsignerInvDetail(Dict bo, PageQuery pageQuery);

    TableDataInfo<BaobiaoSignoutVo> getBaobiaoSignout(Dict bo, PageQuery pageQuery);

    TableDataInfo<BaobiaoJiesuanVo> getBaobiaoJiesuan(Dict bo);

    TableDataInfo<BaobiaoAgenttaxVo> getBaobiaoAgenttax(Dict bo, PageQuery pageQuery);

    TableDataInfo<BaobiaoDrawbackVo> getBaobiaoDrawback(Dict bo, PageQuery pageQuery);

    TableDataInfo<StatInvoiceDeptDZVo> getStatInvoiceDeptDZ(Dict bo, PageQuery pageQuery);

    TableDataInfo<StatInvoiceDeptJSVo> getStatInvoiceDeptJS(Dict bo, PageQuery pageQuery);

    TableDataInfo<StatInvoiceDeptKehuVo> getStatInvoiceDeptKehu(Dict bo, PageQuery pageQuery);

    TableDataInfo<StatInvoiceDeptYewubuVo> getStatInvoiceDeptYewubu(Dict bo, PageQuery pageQuery);
}
