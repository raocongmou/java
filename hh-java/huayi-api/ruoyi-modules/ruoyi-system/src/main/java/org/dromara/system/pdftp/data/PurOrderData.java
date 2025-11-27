package org.dromara.system.pdftp.data;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.bo.IePocontactinfoBo;
import org.dromara.system.domain.bo.IePoproductmBo;
import org.dromara.system.domain.bo.IePurchaseordersBo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PurOrderData {

    @Autowired
    private IIePurchaseordersService iePurchaseordersService ;

    @Autowired
    private IIePocontactinfoService iePocontactinfoService;


    /**
     * 检查当前用户是否可以获取信息
     */
    public boolean checkUser(Map<String, String> map){


        return iePurchaseordersService.checkUser(map);

    }

    public IeVPurchaseOrderSVO getOrderData(Map<String, String> map) {
        IeVPurchaseOrderSVO iePurchaseOrderSVO =  iePurchaseordersService.queryVOById(map.get("PONo"));
        return iePurchaseOrderSVO;
    }


    /**
     * 获取联系信息
     */
    public  Map<String, IePocontactinfoVo> getContactInfo(Map<String, String> map) {

        IePocontactinfoBo iePocontactinfoBo = new IePocontactinfoBo();
        iePocontactinfoBo.setPONO(map.get("PONo"));
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(99);

        TableDataInfo<IePocontactinfoVo> res = iePocontactinfoService.queryPageList(iePocontactinfoBo, pageQuery);
        List<IePocontactinfoVo> rows = res.getRows();
        Map<String, IePocontactinfoVo> identityMap = CollStreamUtil.toIdentityMap(rows, IePocontactinfoVo::getControla);

        return identityMap;
    }
    @Autowired
    private IIePoproductmService iePoproductmService;
    /**
     * 获取采购合同商品
     */
    public  List<IePoproductmVo> getGoodsInfo(Map<String, String> map) {
        IePoproductmBo bo = new IePoproductmBo();
        bo.setPONo(map.get("PONo"));
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(99);
        TableDataInfo<IePoproductmVo> res = iePoproductmService.queryPageList(bo, pageQuery);
        List<IePoproductmVo> rows = res.getRows();

        for (IePoproductmVo iePoproductmVo : rows) {
            //计算金额和税额
            //不含税金额合计
            Double jinebhs = Convert.toDouble(iePoproductmVo.getSubSumValue(), 0.0) / (1.0 + Convert.toDouble(iePoproductmVo.getDTRA(), 0.0)/100.0);
            iePoproductmVo.setJinebhs(NumberUtil.round(jinebhs,2));
            //税额合计
            Double shui = Convert.toDouble(iePoproductmVo.getSubSumValue(), 0.0) - jinebhs;
            iePoproductmVo.setShui(NumberUtil.round(shui,2));

        }

        return rows;

    }
    @Autowired
    private IIeInvcontactinfoService ieInvcontactinfoService;
    @Autowired
    private IIeCmpytinfotService ieCmpytinfotService;




    /**
     * 获取公司信息
     */
    public IeCmpytinfotVo getCmpytinfot(String invoiceno){
        HashMap<String, Object> invContactInfoByInvoiceNo = ieInvcontactinfoService.getInvContactInfoByInvoiceNo(invoiceno);
        //获取公司信息
        IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");

        IeCmpytinfotVo ieCmpytinfotVo = ieCmpytinfotService.queryById(Convert.toLong(b.getContInfoId()));
        CommTools.clearStrBlankone(ieCmpytinfotVo);
        return ieCmpytinfotVo;
    }

}
