package org.dromara.system.exceltp.invoices;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Console;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.exceltp.invoices.data.InvoicesDataExcel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("exportDetailExcel")
public class ExportDetailExcelService implements CommonExcelService{

    @Autowired
    private InvoicesDataExcel objectData;

    /**
     * 导出excel
     * @param map
     * @param response
     */
    @Override
    public void exportExcel(Map<String, String> map, HttpServletResponse response) {


        objectData.checkUser(map);

        //读取联系人信息
        HashMap<String, Object> invContactInfoByInvoiceNo = objectData.getInvcontactinfo(map);

        //获取商品明细

        HashMap<String, Object> resinvoiceMData = objectData.getInvoiceMData(map);

        List<IeInvoicemVo> invoms = BeanUtil.copyToList(Convert.toList(resinvoiceMData.get("ieInvoicemVos")), IeInvoicemVo.class);
        List<HashMap<String, Object>> auomlist = (List<HashMap<String, Object>>) resinvoiceMData.get("collectarr");
        List<HashMap<String, Object>> auoms1list = (List<HashMap<String, Object>>) resinvoiceMData.get("collectuoms1arr");

        Double grossWeighSumtotal = Convert.toDouble(resinvoiceMData.get("GrossWeighSumtotal"));
        Double netWeighSumtotal = Convert.toDouble(resinvoiceMData.get("NetWeighSumtotal"));
        Double volumeSumtotal = Convert.toDouble(resinvoiceMData.get("VolumeSumtotal"));
        Double Piecestotal = Convert.toDouble(resinvoiceMData.get("Piecestotal"));
        //获取出口单证信息
        VIeInvoicesVo vIeInvoicesVo = objectData.getInvoiceData(map);
        //获取公司信息
        IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");
        IeCmpytinfotVo cmpytinfot = objectData.getCmpytinfot(Convert.toInt(b.getContInfoId()));

        //获取附加报关信息
        IeInvoices1Vo ieInvoices1 = objectData.getIeInvoices1(map);


        //报关单需要将商品进行分片
        List<List<IeInvoicemVo>> split = CollUtil.split(invoms, 8);

        //体积单位 获取第一个商品的体积单位
        String volumeUOMS = "";
        if (CollUtil.isNotEmpty(invoms)) {
            volumeUOMS = ObjectUtil.isNotEmpty(invoms.get(0).getVolumeUOMS()) ? invoms.get(0).getVolumeUOMS() : invoms.get(0).getVolumeUom();
        }

        //根据invContactInfoByInvoiceNo B 中的Controlb对印章图进行替换
//        String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
//        boolean showzhang = this.switchZhangTiao(zhang);

        HashMap<String, Object> context = MapUtil.newHashMap();

        context.put("split", split);
        context.put("cmpytinfot", cmpytinfot);
        context.put("auomlist", auomlist);
        context.put("auoms1list", auoms1list);
        context.put("invoms", invoms);
        context.put("contactinfo", invContactInfoByInvoiceNo);
        context.put("gwtotal", grossWeighSumtotal);
        context.put("nwtotal", netWeighSumtotal);
        context.put("voltotal", volumeSumtotal);
        context.put("piecestotal", Piecestotal);
//            context.put("objtext", objtext);
        context.put("invo", vIeInvoicesVo);
        context.put("invo1", ieInvoices1);
        context.put("subpricetotal", Convert.toDouble(resinvoiceMData.get("SubPricetotal")));
        context.put("volumeUOMS", volumeUOMS);
//        context.put("showzhang", showzhang);

        Console.log(context);
        ExcelUtil.exportTemplateMultiList(context, "明细单.xlsx", "template/invoices/明细单.xlsx", response);


    }
}
