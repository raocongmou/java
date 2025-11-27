package org.dromara.system.pdftp.data;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.IeJesuanPayBo;
import org.dromara.system.domain.bo.IeJesuanSetBo;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.service.impl.IeJesuanSetServiceImpl;
import org.dromara.system.service.impl.IeJiesuanSServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;

@Component
public class JiesuanData {

    @Autowired
    private IeJiesuanSServiceImpl ieJiesuanSService;
    @Autowired
    private IeJesuanSetServiceImpl ieJesuanSetService;

    /**
     * 检查当前用户是否可以获取信息
     */
    public boolean checkUser(Map<String, String> map){


        return ieJiesuanSService.checkUser(map);

    }

    /**
     * 获取结算单信息
     * @param SID
     * @return
     */
    public IeJiesuanSVo getJiesuanData(Long SID) {

        return ieJiesuanSService.queryById(SID);
    }

    /**
     * 获取收汇信息
     *
     * @param SID
     * @return
     */
    public List<LinkedHashMap<String, Object>> getJesuanSetData(Long SID) {
        IeJesuanSetBo bo = new IeJesuanSetBo();
        bo.setSID(SID);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(999);

        TableDataInfo<LinkedHashMap<String, Object>> shouhuixinxi = ieJesuanSetService.shouhuixinxi(bo, pageQuery);
        return shouhuixinxi.getRows();
    }

    /**
     * 获取开票信息
     *
     * @return
     */
    public List<LinkedHashMap<String, Object>> getkaipiaoList(String InvoiceNo) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(999);
        HashMap<String, Object> map =MapUtil.newHashMap();
        map.put("InvoiceNo",InvoiceNo);
        HashMap<String, Object> kaipiaomap = ieJiesuanSService.kaipiaolist(map, pageQuery);
        List<LinkedHashMap<String, Object>> kaipiaolist =(List<LinkedHashMap<String, Object>>) kaipiaomap.get("kaipiaolist");
        //合计开票信息
        Map<Object, List<LinkedHashMap<String, Object>>> groupedvendorno = CollStreamUtil.groupByKey(kaipiaolist, item -> item.get("vendorno"));
        List<LinkedHashMap<String, Object>> mergedList = new ArrayList<>();
        groupedvendorno.forEach((vendorno, list) -> {
            // 取第一条记录作为基准
            LinkedHashMap<String, Object> base = ObjectUtil.cloneByStream(list.get(0));

            // 使用Hutool求和并保留两位小数
            BigDecimal total = list.stream()
                .map(item -> Convert.toBigDecimal(item.get("noteamount")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            base.put("noteamount", NumberUtil.round(total, 2));

            //计算 退税金额 =  tsje
            BigDecimal tsjetotal = list.stream()
                .map(item -> Convert.toBigDecimal(item.get("tsje")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            base.put("tuishuije", NumberUtil.round(tsjetotal, 2));
            mergedList.add(0,base);
        });


        return mergedList;
    }


    /**
     * 获取付款信息
     */
    public List<LinkedHashMap<String, Object>> getJesuanPayData(Long SID) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(999);
        IeJesuanPayBo bo = new IeJesuanPayBo();
        bo.setSID(SID);

        TableDataInfo<LinkedHashMap<String, Object>> fukuanxinxi = ieJiesuanSService.fukuanxinxi(bo, pageQuery);

        return fukuanxinxi.getRows();
    }






}
