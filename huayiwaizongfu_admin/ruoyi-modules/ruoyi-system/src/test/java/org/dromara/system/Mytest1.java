package org.dromara.system;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import net.sf.jsqlparser.JSQLParserException;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.system.domain.IeInvoices1;
import org.dromara.system.domain.IeSysRiskBasedata;
import org.dromara.system.domain.VInvoicesJd;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeInvoicemVo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.pdftp.data.InvoicesData;
import org.dromara.system.service.VIeInvoicesService;
import org.dromara.system.service.impl.*;
import org.dromara.system.tools.HttpAPIXsx;
import org.dromara.system.tools.NumberToWordsConverter;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@SpringBootTest
@RunWith(SpringRunner.class)
public class Mytest1 {


    @Test
    public void test1() throws JSQLParserException {

        IeFileprocessServiceImpl bean = SpringUtil.getBean(IeFileprocessServiceImpl.class);

        spFileaudit spFileaudit = new spFileaudit();
        spFileaudit.setObjid(0);
        spFileaudit.setObjectno("SD01");
        spFileaudit.setObjno("SA123456");
        spFileaudit.setObjname("出口单证");
        spFileaudit.setObjpriority(3);
        spFileaudit.setEmployeeid(1988);
        spFileaudit.setDeptid(192);
        DateTime dateTime = DateUtil.parseDate("2025-02-04");
        spFileaudit.setObjdate(dateTime);
        spFileaudit.setLastauditdate(DateUtil.offsetDay(dateTime,7));
        spFileaudit.setProposercmnt("ssssssss");
//        spFileaudit.setEmployeeid2(0);
        spFileaudit.setAuditgroupno("AG372");
        spFileaudit.setContral("2");
        spFileaudit.setEmployeeid2(1995);
        spFileaudit.setApplytype(1);

//        HashMap<String, Object> auditapply = bean.auditapply(spFileaudit);

//        bean.getNextAudit(mp)


//        PageQuery querypage = new PageQuery();
//        querypage.setPageNum(1);
//        querypage.setPageSize(10);

//        QueryWrapper<VIeInvoices> qw = new QueryWrapper<>();
//        qw.eq("InvoiceNo","222");
//        TableDataInfo<IeJiesuanSVo> getlist = bean.getlist(1989,bo, querypage);

//        VIeInvoicesVo vvv= BeanUtil.toBean(one, VIeInvoicesVo.class);


//        System.out.println(auditapply);
    }

    @Autowired
    private IeDocFilesServiceImpl ieDocFilesService;
    @Autowired
    private CommFuncServiceImpl commFuncService;

    @Test
//    @Transactional
    public void test2() throws JSQLParserException, IOException {
        IeFileprocessServiceImpl bean = SpringUtil.getBean(IeFileprocessServiceImpl.class);

        HashMap<String, Object> map = MapUtil.newHashMap();
        map.put("objectno","SD01");
        map.put("objid",169307);
        map.put("objno","EA3075-25008");
        map.put("audittype",1);
        map.put("auditclass",1);

        List<HashMap<String, Object>> hashMaps = bean.spGetAuditgroup(map);
        System.out.println(hashMaps);
    }


    @Test
    public void deltest4() throws JSQLParserException {
        InvoicesData bean = SpringUtil.getBean(InvoicesData.class);
        HashMap<String, String> map = MapUtil.newHashMap();
        map.put("InvoiceNo","EA001-24050");
        HashMap<String, Object> invoiceMData = bean.getInvoiceMData(map);
        List<IeInvoicemVo> invoms = BeanUtil.copyToList(Convert.toList(invoiceMData.get("ieInvoicemVos")), IeInvoicemVo.class);

        //报关单需要将商品进行分片
        List<List<IeInvoicemVo>> split = CollUtil.split(invoms, 5);
        System.out.println(split);
    }


    @Test
    public void test3() throws JSQLParserException {


        IeJiesuanSServiceImpl bean = SpringUtil.getBean(IeJiesuanSServiceImpl.class);
        JSONObject entries = new JSONObject();
        entries.set("IeJiesuanS",new JSONObject().set("invoiceno","EA4203-24009"));
        bean.checkBfApproval(entries);
    }

    @Test
    public void test4() throws JSQLParserException {

        IeInvoicesServiceImpl bean = SpringUtil.getBean(IeInvoicesServiceImpl.class);
        IeInvoicesBo ieInvoicesBo = new IeInvoicesBo();
        ieInvoicesBo.setInvoiceDate(DateUtil.parse("2025-02-04"));
        ieInvoicesBo.setCountryNameE("Syrian Arab Republic");
        ieInvoicesBo.setDiscComm("Israel");
        ieInvoicesBo.setConamejc("HYIE");


    }

    @Test
    public void test5() throws Exception {
//        IeJiesuanSServiceImpl bean = SpringUtil.getBean(IeJiesuanSServiceImpl.class);
//        bean.queryById(212079L);
        BigDecimal bigDecimal = new BigDecimal("0.00000001");
        String plainString = bigDecimal.toPlainString();
        Double aDouble = Convert.toDouble(plainString);
        String s = NumberUtil.decimalFormat("#.########", bigDecimal);
        System.out.println(aDouble);
    }


    @Test
    public void test6() throws Exception {
        String userId = "HYCW003";
        String key = "ddb9204bc63c42049b1cad68aaad3ea0";
        String BASEURL = "http://wl.gywzf.com";//当前是测试地址以后会更换
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = LocalDateTime.now().format(format);
        String token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJsb2dpblR5cGUiOiJsb2dpbiIsImxvZ2luSWQiOiJzeXNfdXNlcjoxOTkwIiwicm5TdHIiOiJuYTE1QXlDc09sbVM2azJUTzFaUUxVbTQ5Wks2VDQ5aSIsImNsaWVudGlkIjoiZTVjZDdlNDg5MWJmOTVkMWQxOTIwNmNlMjRhN2IzMmUiLCJ0ZW5hbnRJZCI6IjAwMDAwMCIsInVzZXJJZCI6MTk5MCwidXNlck5hbWUiOiJIWUNXMDAzIiwiZGVwdElkIjowLCJkZXB0TmFtZSI6IiIsImRlcHRDYXRlZ29yeSI6IiJ9.fDi566CZeO5rMFdMOWwjF8hOlPMPigGXx3WXax-5Q5w";//你们的token
        String sign = SecureUtil.md5(key + userId.toUpperCase() + timestamp).toUpperCase();

        HttpAPIXsx httpAPIXsx = new HttpAPIXsx(BASEURL, token);

        JSONObject query = new JSONObject();
        query.set("userId",userId);
        query.set("token",token);
        String queryString = httpAPIXsx.getQueryString(query);
        String url = BASEURL + "/connect/auth?" + queryString;
//        String url = BASEURL + "/connect/auth?token=" + token
//            + "&userId=" + userId
//            + "&timestamp=" + timestamp
//            + "&sign=" + sign;

        Console.log(url);
    }


    @Test
    public void test7() throws Exception {
        String token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJsb2dpblR5cGUiOiJsb2dpbiIsImxvZ2luSWQiOiJzeXNfdXNlcjoxOTk2Iiwicm5TdHIiOiJxcW9jMjNPNWFxNlpZalRPYmVSaDRvRXRUdDF6SWJRbyIsImNsaWVudGlkIjoiZTVjZDdlNDg5MWJmOTVkMWQxOTIwNmNlMjRhN2IzMmUiLCJ0ZW5hbnRJZCI6IjAwMDAwMCIsInVzZXJJZCI6MTk5NiwidXNlck5hbWUiOiJIWURaMDAyIiwiZGVwdElkIjowLCJkZXB0TmFtZSI6IiIsImRlcHRDYXRlZ29yeSI6IiJ9.JXbgi2whh5vDZTcg2IyQJICwQxCJGdmjtEJB12aV3TA";
        //http://localhost:8088替换成真实的域名
        HttpAPIXsx httpAPIXsx = new HttpAPIXsx("http://localhost:8088",token);
        HashMap<String, Object> objectObjectHashMap = MapUtil.newHashMap();
        objectObjectHashMap.put("xsx",1111);
        JSONObject entries = httpAPIXsx.get("http://localhost:8088/system/test/getUserinfo", objectObjectHashMap);
        System.out.println(entries);

    }
}
