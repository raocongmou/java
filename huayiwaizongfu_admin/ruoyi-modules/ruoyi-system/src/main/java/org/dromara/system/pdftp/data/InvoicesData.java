package org.dromara.system.pdftp.data;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.convert.NumberWordFormatter;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.IeInvoiceAttach1;
import org.dromara.system.domain.IeInvoices1;
import org.dromara.system.domain.PubCountryx;
import org.dromara.system.domain.VIeInvoices;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.*;
import org.dromara.system.service.impl.PubCountryxServiceImpl;
import org.dromara.system.tools.CommTools;
import org.dromara.system.tools.NumberToWordsConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 出口单证PDF打印所需数据
 */
@Component
public class InvoicesData {

    @Autowired
    private IIeInvcontactinfoService ieInvcontactinfoService;
    @Autowired
    private VIeInvoicesService vieInvoicesService;
    @Autowired
    private IIeInvoicemService ieInvoicemService;
    @Autowired
    private IIeInvoiceAttach1Service ieInvoiceAttach1Service;

    @Autowired
    private IIeCmpytinfotService ieCmpytinfotService;

    @Autowired
    private IIeInvoices1Service ieInvoices1Service;

    @Autowired
    private PubCountryxServiceImpl pubCountryxService;


    /**
     * 检查当前用户是否可以获取信息
     */
    public boolean checkUser(Map<String, String> map){
        return vieInvoicesService.checkUser(map);

    }


    /**
     * 获取公司信息
     */
    public IeCmpytinfotVo getCmpytinfot(Integer continfoid){
        IeCmpytinfotVo ieCmpytinfotVo = ieCmpytinfotService.queryById(Long.valueOf(continfoid));
        CommTools.clearStrBlankone(ieCmpytinfotVo);
        return ieCmpytinfotVo;
    }

    /**
     *  获取数据
     * @param map
     * @return
     */
    public VIeInvoicesVo getInvoiceData(Map<String, String> map) {



        QueryWrapper<VIeInvoices> qw = new QueryWrapper<>();
        qw.eq("InvoiceNo",Convert.toStr(map.get("InvoiceNo")));
        VIeInvoices one = vieInvoicesService.getOne(qw);
        CommTools.clearStrBlankone(one);

        //单据打印的英文大写和出口单证表中的TotalAmountW值不一样
        //规则 字符串='SAY TOTAL'+币别+金额合计英文 + 'ONLY.'
        String totalAmountW =StrUtil.format("SAY TOTAL {} {} ONLY.",one.getCurrencyCode(), NumberToWordsConverter.convert(one.getTotalPrice()));
        one.setTotalAmountW(totalAmountW);

        return BeanUtil.toBean(one, VIeInvoicesVo.class);
    }

    /**
     * 获取国家地区信息
     * @param DiscComm
     * @return
     */
    public PubCountryx getPubCountryx(String DiscComm) {
        //获取贸易国中文
        LambdaQueryWrapper<PubCountryx> pubCountryxLambdaQueryWrapper = Wrappers.lambdaQuery(PubCountryx.class);
        pubCountryxLambdaQueryWrapper.eq(PubCountryx::getCountrynameE, DiscComm);
        PubCountryx pubCountryx = pubCountryxService.getOne(pubCountryxLambdaQueryWrapper);
//        String disccommc = StrUtil.trim(pubCountryx.getCountryName());
        return CommTools.clearStrBlankone(pubCountryx);
    }

    /**
     * 获取单证附加信息  ie_Invoices1
     */

    public IeInvoices1Vo getIeInvoices1(Map<String, String> map) {
        IeInvoices1Vo ieInvoices1Vo = ieInvoices1Service.queryByNo(map.get("InvoiceNo"));
        CommTools.clearStrBlankone(ieInvoices1Vo);
        ieInvoices1Vo.setExportDateText(DateUtil.format(ieInvoices1Vo.getExportDate(), "yyyy-MM-dd"));
        ieInvoices1Vo.setSbdateText(DateUtil.format(ieInvoices1Vo.getSbdate(), "yyyy-MM-dd"));
        return ieInvoices1Vo;
    }

    /**
     * 获取商品明细
     * @param map
     * @return
     */
    public HashMap<String, Object> getInvoiceMData(Map<String, String> map) {
        return ieInvoicemService.getPDFdata(map);

    }


    public HashMap<String, Object> getInvcontactinfo(Map<String, String> map) {
        return ieInvcontactinfoService.getInvContactInfoByInvoiceNo(Convert.toStr(map.get("InvoiceNo")));
    }

    public List<IeInvoiceAttach1Vo> getInvoiceAttach1Info(Map<String, String> map) {
        return null;
    }

    public String getObjtext(Map<String, String> map) {
        QueryWrapper<IeInvoiceAttach1> qw = new QueryWrapper<>();
        qw.eq("objectno","SD02").eq("invoiceno",Convert.toStr(map.get("InvoiceNo")));
        IeInvoiceAttach1Vo ieInvoiceAttach1Vo = ieInvoiceAttach1Service.selectVoOne(qw);
        return ieInvoiceAttach1Vo == null ? "" : ieInvoiceAttach1Vo.getObjText();
    }

    /**
     * 获取保险内容
     * @param map
     * @return
     */
    public String getbaoxian(Map<String, String> map) {
        QueryWrapper<IeInvoiceAttach1> qw = new QueryWrapper<>();
        qw.eq("objectno","SM071").eq("invoiceno",Convert.toStr(map.get("InvoiceNo")));
        IeInvoiceAttach1Vo ieInvoiceAttach1Vo = ieInvoiceAttach1Service.selectVoOne(qw);
        CommTools.clearStrBlankone(ieInvoiceAttach1Vo);
        return ieInvoiceAttach1Vo == null ? "" : ieInvoiceAttach1Vo.getObjText();
    }
}
