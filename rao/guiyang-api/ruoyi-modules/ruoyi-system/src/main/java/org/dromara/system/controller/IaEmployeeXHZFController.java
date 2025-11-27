package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.IeCmpytinfot;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.excelvo.DynamicHeaderHandler;
import org.dromara.system.domain.excelvo.IaEmployeexExcelVo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.mapper.IeCmpytinfotMapper;
import org.dromara.system.service.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 合作方信息
 * 前端访问路由地址为:/system/EmployeeXHZF
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/EmployeeXHZF")
public class IaEmployeeXHZFController extends BaseController {

    private final IIaEmployeexService iaEmployeexService;
    private final IHrEntrustinfoService hrEntrustinfoService;
    private final IHrWorkexperienceService iHrWorkexperienceService;


    /**
     * 查询合作方信息列表
     */
//    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:EmployeeXHZFWork:list"}, mode = SaMode.OR)
    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IaEmployeexVo> list(IaEmployeexBo bo, PageQuery pageQuery) {
        //添加查询条件
        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",true);

        return iaEmployeexService.queryPageListHzf(bo, pageQuery);
    }

    /**
     * 查询合作方资料  有动态头的
     */
    @SaCheckPermission("system:EmployeeXHZFWork:list")
    @GetMapping("/listHZFWithWork")
    public HashMap<String, Object> listForWork(IaEmployeexBo bo, PageQuery pageQuery){
        //添加查询条件
        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",true);
        pageQuery.setPageSize(-1);
        TableDataInfo<IaEmployeexVo> res = iaEmployeexService.queryPageListHzfWithWork(bo, pageQuery);

//        JSONObject obj = JSONUtil.createObj();
        HashMap<String, Object> obj = MapUtil.newHashMap();
        ArrayList<LinkedHashMap<String,Object>> arr = new ArrayList<>();
        List<String> sortedNames = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(res.getRows())){
            Map<String, Object> iaEmployeexExcelVos = iaEmployeexService.parseEmployeeXHZFForWork(res.getRows());
            sortedNames = (List<String>) iaEmployeexExcelVos.get("sortedNames");

            List<IaEmployeexExcelVo> iaEmployeexVos =(List<IaEmployeexExcelVo>) iaEmployeexExcelVos.get("iaEmployeexVos");

            //需要重新构建返回的数据
            for (IaEmployeexExcelVo vo : iaEmployeexVos){
                //1.拿到动态数据
//            LinkedHashMap<String, Object> dynamicData = vo.getDynamicData();

//                JSONObject parseDynamicData = JSONUtil.parseObj(vo.getDynamicData(),false);
                Dict parseDynamicData = BeanUtil.toBean(vo.getDynamicData(), Dict.class);
                //vo转换成JSONObject
//                JSONObject parseObj = JSONUtil.parseObj(vo,true);
                Dict parseObj =  BeanUtil.toBean(vo, Dict.class);
                //parseDynamicData的数据拼接到parseObj中
                parseObj.putAll(parseDynamicData);
                LinkedHashMap<String,Object> bean =(LinkedHashMap<String,Object>) BeanUtil.toBean(parseObj, LinkedHashMap.class);
                arr.add(bean);

            }
        }


        TableDataInfo<LinkedHashMap<String,Object>> build = TableDataInfo.build(arr);
        build.setTotal(arr.size());
        obj.put("tableinfo",build);

        //循环sortedNames
        JSONArray arrfields = new JSONArray();
        for (int i = 0; i < sortedNames.size(); i++) {
            JSONObject entries = new JSONObject();
            entries.set("field","work"+i);
            entries.set("title",sortedNames.get(i));
            arrfields.add(entries);
        }
        obj.put("columns",arrfields);

        return obj;
    }

    /**
     * 导出合作方资料列表
     */
    @SaCheckPermission("system:EmployeeXHZFWork:export")
    @Log(title = "合作方资料", businessType = BusinessType.EXPORT)
    @PostMapping("/exportForWork")
    public void exportForWork(IaEmployeexBo bo, HttpServletResponse response){
        //添加查询条件
        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",true);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        TableDataInfo<IaEmployeexVo> iaEmployeexVoTableDataInfo = iaEmployeexService.queryPageListHzf(bo, pageQuery);
        List<IaEmployeexVo> rows = iaEmployeexVoTableDataInfo.getRows();
//        List<IaEmployeexExcelVo> iaEmployeexExcelVos = BeanUtil.copyToList(rows, IaEmployeexExcelVo.class);

        //循环赋值
        Map<String, Object> iaEmployeexExcelVos = iaEmployeexService.parseEmployeeXHZFForWork(rows);
        List<String> sortedNames = (List<String>) iaEmployeexExcelVos.get("sortedNames");
        Map<String, String> map = new HashMap<>();
        map.put("total", Convert.toStr(rows.size()));
        //这里需要构建动态头
        DynamicHeaderHandler handler = new DynamicHeaderHandler();
        List<IaEmployeexExcelVo> iaEmployeexVos =(List<IaEmployeexExcelVo>) iaEmployeexExcelVos.get("iaEmployeexVos");
        for (IaEmployeexExcelVo vo : iaEmployeexVos) {
            handler.invoke(vo, null);
        }

        List<List<String>> head = handler.buildFullHeader(sortedNames);
        List<List<Object>> data = handler.buildDataList();
        List<Object> row = new ArrayList<>();
        row.add(0, "人数合计：");
        row.add(1, map.get("total"));
        data.add(row);
        ExcelUtil.exportExcelCust(data,head,"合作方资料导出",response);
    }

    /**
     * 导出合作方信息列表
     */
    @SaCheckPermission("system:EmployeeXHZF:export")
    @Log(title = "合作方信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IaEmployeexBo bo, HttpServletResponse response) {
        //添加查询条件
        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",true);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);


        TableDataInfo<IaEmployeexVo> iaEmployeexVoTableDataInfo = iaEmployeexService.queryPageListHzf(bo, pageQuery);
        List<IaEmployeexVo> rows = iaEmployeexVoTableDataInfo.getRows();
//        List<IaEmployeexExcelVo> iaEmployeexExcelVos = BeanUtil.copyToList(rows, IaEmployeexExcelVo.class);

        List<IaEmployeexExcelVo> iaEmployeexExcelVos = iaEmployeexService.parseEmployeeXHZF(rows);
        Map<String, String> map = new HashMap<>();
        map.put("total", Convert.toStr(iaEmployeexVoTableDataInfo.getTotal()));
        //用easyexcel模板导出
        Map<String, Object> multiListMap = new HashMap<>();
        multiListMap.put("wtf", iaEmployeexExcelVos);
        multiListMap.put("map", map);
        ExcelUtil.exportTemplateMultiList(multiListMap, "合作方信息导出.xlsx", "template/合作方信息导出.xlsx", response);

//

    }

    /**
     * 获取合作方信息详细信息
     *
     * @param EmployeeID 主键
     */
    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{EmployeeID}")
    public R<IaEmployeexVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long EmployeeID) {

        IaEmployeexBo bo = new IaEmployeexBo();
        bo.setEmployeeID(EmployeeID);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);

        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",true);
        TableDataInfo<IaEmployeexVo> iaEmployeexVoTableDataInfo = iaEmployeexService.queryPageListHzf(bo, pageQuery);
        return R.ok(iaEmployeexVoTableDataInfo.getRows().get(0));
    }

    /**
     * 新增合作方信息
     */
    @SaCheckPermission("system:EmployeeXHZF:add")
    @Log(title = "合作方信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<JSONObject> add(@RequestBody JSONObject param) {
        JSONObject obj = JSONUtil.createObj();
        obj.set("EmployeeID",iaEmployeexService.addHzf(param));
        obj.set("EmployeeNo",param.getJSONObject("employeex").getStr("EmployeeNo"));
        return R.ok(obj);
    }

    /**
     * 修改合作方信息
     */
    @SaCheckPermission("system:EmployeeXHZF:edit")
    @Log(title = "合作方信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<JSONObject> edit(@RequestBody JSONObject param) {
        iaEmployeexService.editHzf(param);
        JSONObject obj = JSONUtil.createObj();
        obj.set("EmployeeID",param.getJSONObject("employeex").getStr("EmployeeID"));
        obj.set("EmployeeNo",param.getJSONObject("employeex").getStr("EmployeeNo"));
        return R.ok(obj);
    }

    /**
     * 删除合作方信息
     *
     * @param EmployeeIDs 主键串
     */
    @SaCheckPermission("system:EmployeeXHZF:remove")
    @Log(title = "合作方信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{EmployeeIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] EmployeeIDs) {
        iHrWorkexperienceService.deleteByempIds(List.of(EmployeeIDs));
        return toAjax(iaEmployeexService.delHZF(List.of(EmployeeIDs)));
    }


    /**
     * 获取合作方资料列表
     */
    @SaCheckPermission("system:EmployeeXHZF:edit")
    @GetMapping("/listForHrWork")
    public TableDataInfo<HrWorkexperienceVo> listForInvClaim(HrWorkexperienceBo bo) {
        if (bo.getEmployeeID() ==  null){
            throw new ServiceException("请选择用户");
        }
        List<HrWorkexperienceVo> list = iaEmployeexService.listForHrWork(bo);
        return TableDataInfo.build(list);
    }

    /**
     * 获取基础信息
     */
    @SaCheckPermission("system:EmployeeXHZF:edit")
    @GetMapping("/getHrEntrustinfo")
    public R<HrEntrustinfoVo> getHrEntrustinfo(Long EmployeeID) {
        HrEntrustinfoVo vo =hrEntrustinfoService.getinfoByEmployeeID(EmployeeID);
        return R.ok(vo);
    }


    /**
     * 获取合作方管理查询列表
     */
    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/baobiao/list")
    public TableDataInfo<Dict> baobiaoList(IaEmployeexBo bo, PageQuery pageQuery) {

        VIeInvoicesService vieInvoicesService = SpringUtils.getBean(VIeInvoicesService.class);
        TableDataInfo<Dict> iaEmployeexVoTableDataInfo = vieInvoicesService.queryHezcxList(bo, pageQuery);
        List<Dict> rows = iaEmployeexVoTableDataInfo.getRows();
        //循环rows
        IIeCmpytinfotService iIeCmpytinfotService = SpringUtils.getBean(IIeCmpytinfotService.class);



        for (Dict row : rows) {
            IeCmpytinfotVo resvoi = iIeCmpytinfotService.queryCoNameByCoNameJc(row.getStr("conamejc"));
            if(ObjectUtil.isNotEmpty(resvoi)){
                row.put("coname", resvoi.getConame());
            }else{
                row.put("coname", "");
            }

        }

        return iaEmployeexVoTableDataInfo;
    }

    /**
     * 获取合作方管理报表 -- 订单数据 分页
     */
    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/baobiao/inv")
    public TableDataInfo<VIeInvoicesVo> baobiaoInv(IeInvoicesBo bo,PageQuery pageQuery) {
        Long empid = LoginHelper.getLoginUser().getEmployeeid();
        VIeInvoicesService vieInvoicesService = SpringUtils.getBean(VIeInvoicesService.class);
        bo.getParams().put("ExportDateNotNull","1");
        TableDataInfo<VIeInvoicesVo> vIeInvoicesVoTableDataInfo = vieInvoicesService.getvInvoiceList(empid.intValue(), bo, pageQuery);
        return vIeInvoicesVoTableDataInfo;
    }

    /**
     * 获取合作方管理报表 -- 关联报表
     */
    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/baobiao/dechead")
    public TableDataInfo<DecHeadPageVo> baobiaoDechead(DecHeadPageBo bo, PageQuery pageQuery) {

        pageQuery.setPageSize(-1);
        pageQuery.setPageNum(1);
        pageQuery.setOrderByColumn("pkid");
        IDecHeadService decHeadService = SpringUtils.getBean(IDecHeadService.class);
        TableDataInfo<DecHeadPageVo> decHeadPageVoTableDataInfo = decHeadService.queryPageList(bo, pageQuery);
        return decHeadPageVoTableDataInfo;
    }

    /**
     *  获取CRM有关该客户的信息
     */
    @SaCheckPermission(value = {"system:EmployeeXHZF:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/baobiao/crm")
    public R<FaFacrmCustomerVo> baobiaoCrm(FaFacrmCustomerBo bo) {
        IFaFacrmCustomerService iFaFacrmCustomerService = SpringUtils.getBean(IFaFacrmCustomerService.class);
        return R.ok(iFaFacrmCustomerService.queryByUserid(bo.getUserId()));
    }
}
