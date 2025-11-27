package org.dromara.system.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.system.domain.IeTable3x;
import org.dromara.system.domain.form.BaseDataEnum;
import org.dromara.system.mapper.IeTable3xMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ErpEnumDataService {

    private final IeTable3xMapper ieTable3xMapper;

    private static List<BaseDataEnum> payCoTypeList = new ArrayList<>();
    private static List<BaseDataEnum> payStatusList = new ArrayList<>();
    private static List<BaseDataEnum> itemPayTypeList = new ArrayList<>();
    private static List<BaseDataEnum> itemAccCodeList = new ArrayList<>();
    private static List<BaseDataEnum> poInvRzFlagList = new ArrayList<>();
    private static List<BaseDataEnum> poInvoiceTypeList = new ArrayList<>();
    private static List<BaseDataEnum> poInvoiceTypeQueryList = new ArrayList<>();

    static {
        payCoTypeList.add(new BaseDataEnum("C", "国外公司"));
        payCoTypeList.add(new BaseDataEnum("V", "国内公司"));
        payCoTypeList.add(new BaseDataEnum("I", "保险公司"));
        payCoTypeList.add(new BaseDataEnum("T", "运输公司"));
        payCoTypeList.add(new BaseDataEnum("O", "其他单位"));
        payStatusList.add(new BaseDataEnum("0A", "未付款"));
        payStatusList.add(new BaseDataEnum("00", "付款成功"));
        payStatusList.add(new BaseDataEnum("01", "付款待提交"));
        payStatusList.add(new BaseDataEnum("02", "付款流程中"));
        payStatusList.add(new BaseDataEnum("03", "等待银行结果"));
        payStatusList.add(new BaseDataEnum("95", "付款已删除"));
        payStatusList.add(new BaseDataEnum("96", "付款已打回"));
        payStatusList.add(new BaseDataEnum("97", "付款不存在"));
        payStatusList.add(new BaseDataEnum("98", "付款失败"));
        payStatusList.add(new BaseDataEnum("99", "其他状态"));
        payStatusList.add(new BaseDataEnum("E0", "提交失败"));
        payStatusList.add(new BaseDataEnum("E0", "提交失败"));
        payStatusList.add(new BaseDataEnum("E0", "提交失败"));
        itemAccCodeList.add(new BaseDataEnum("1", "货款"));
        itemAccCodeList.add(new BaseDataEnum("0", "费用"));
        itemPayTypeList.add(new BaseDataEnum("0", "利润支出"));
        itemPayTypeList.add(new BaseDataEnum("1", "成本支出"));

        poInvRzFlagList.add(new BaseDataEnum("0", "未认证"));
        poInvRzFlagList.add(new BaseDataEnum("1", "已认证"));
        poInvRzFlagList.add(new BaseDataEnum("2", "认证过程中"));
        poInvRzFlagList.add(new BaseDataEnum("3", "认证失败"));
        poInvRzFlagList.add(new BaseDataEnum("4", "提交认证失败"));
        poInvRzFlagList.add(new BaseDataEnum("100", "单据失控(网)"));
        poInvRzFlagList.add(new BaseDataEnum("200", "单据作废(网)"));
        poInvRzFlagList.add(new BaseDataEnum("300", "单据红冲(网)"));
        poInvRzFlagList.add(new BaseDataEnum("400", "单据异常(网)"));
        poInvRzFlagList.add(new BaseDataEnum("800", "已全额冲红"));
        poInvRzFlagList.add(new BaseDataEnum("1000", "已认证(网)"));


        poInvoiceTypeList.add(new BaseDataEnum("01", "专票"));
        poInvoiceTypeList.add(new BaseDataEnum("04", "普票"));
        poInvoiceTypeList.add(new BaseDataEnum("08", "电子专票"));
        poInvoiceTypeList.add(new BaseDataEnum("10", "电子普票"));
        poInvoiceTypeList.add(new BaseDataEnum("31", "全电专票"));
        poInvoiceTypeList.add(new BaseDataEnum("22", "全电普票"));
        poInvoiceTypeList.add(new BaseDataEnum("185", "全电纸专"));

        poInvoiceTypeQueryList.add(new BaseDataEnum("I", "专票"));
        poInvoiceTypeQueryList.add(new BaseDataEnum("C", "普票"));


    }

    public ErpEnumDataService(IeTable3xMapper ieTable3xMapper) {
        this.ieTable3xMapper = ieTable3xMapper;
    }


    public Map<String, List<BaseDataEnum>> selectPoInvNet() {
        Map<String, List<BaseDataEnum>> map = new HashMap<>();
        map.put("rzFlag", poInvRzFlagList);
        map.put("poInvoiceType", poInvoiceTypeList);
        map.put("poInvoiceTypeQuery", poInvoiceTypeQueryList);
//        map.put("itemAccCode", itemAccCodeList);
//        map.put("itemPayType", itemPayTypeList);

        return map;
    }


    public Map<String, List<BaseDataEnum>> selectPayBaseDataEnum() {
        Map<String, List<BaseDataEnum>> map = new HashMap<>();
        map.put("coType", payCoTypeList);
        map.put("payStatus", payStatusList);
        map.put("itemAccCode", itemAccCodeList);
        map.put("itemPayType", itemPayTypeList);
        List<String> strings = new ArrayList<>();
        strings.add("PayType");
        strings.add("PayMode");
        strings.add("CostFee");
        QueryWrapper<IeTable3x> quer = new QueryWrapper<>();
        quer.in("RefObj", strings);
        List<IeTable3x> ieTable3xes = ieTable3xMapper.selectList(quer);

        if (CollectionUtils.isEmpty(ieTable3xes)) {
            return map;
        }
        List<BaseDataEnum> payTypeList = new ArrayList<>();
        List<BaseDataEnum> payModeList = new ArrayList<>();
        List<BaseDataEnum> payItemList = new ArrayList<>();
        for (IeTable3x ieTable3x : ieTable3xes) {
            String refObj = StringUtils.trim(ieTable3x.getRefObj());
            String refValue = StringUtils.trim(ieTable3x.getRefValue());
            if ("PayMode".equals(refObj)) {
                payModeList.add(new BaseDataEnum(refValue, refValue));
            } else if ("PayType".equals(refObj)) {
                payTypeList.add(new BaseDataEnum(refValue, refValue));
            } else if ("CostFee".equals(refObj)) {
                String acctCode = StringUtils.trimToEmpty(ieTable3x.getAcctCode());
                if ("".equals(acctCode)) {
                    acctCode = "0";
                }
                payItemList.add(new BaseDataEnum(refValue, refValue, acctCode));
            }
        }
        map.put("payType", payTypeList);
        map.put("payMode", payModeList);
        map.put("itemPayItem", payItemList);
        return map;
    }


    public List<BaseDataEnum> getPayCoTypeList() {
        return payCoTypeList;
    }

    public List<BaseDataEnum> getPayStatusList() {
        return payStatusList;
    }

    public List<BaseDataEnum> getItemPayTypeList() {
        return itemPayTypeList;
    }

    public List<BaseDataEnum> getItemAccCodeList() {
        return itemAccCodeList;
    }


    public String getPoInvType(String rzFlag) {
        List<BaseDataEnum> collect = poInvRzFlagList.stream().filter(item -> item.getCode().equals(rzFlag)).
            collect(Collectors.toList());
        if (CollectionUtils.isEmpty(collect)) {
            return null;
        }
        return collect.get(0).getName();
    }
}
