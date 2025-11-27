package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.system.domain.vo.PubDatasharegrpVo;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;
import org.dromara.system.service.IPubDatasharegrpService;
import org.dromara.system.service.IPubDatasharegrpmService;
import org.dromara.system.service.VEmpService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 共享组
 * 前端访问路由地址为:/system/datasharegrp
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/datasharegrp")
public class PubDatasharegrpController extends BaseController {

    private final IPubDatasharegrpService pubDatasharegrpService;

    /**
     * 查询共享组列表
     */
    @SaCheckPermission("system:datashares:list")
    @GetMapping("/list")
    public TableDataInfo<PubDatasharegrpVo> list(PubDatasharegrpBo bo, PageQuery pageQuery) {
        return pubDatasharegrpService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出共享组列表
     */
    @SaCheckPermission("system:datashares:export")
    @Log(title = "共享组", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubDatasharegrpBo bo, HttpServletResponse response) {
        List<PubDatasharegrpVo> list = pubDatasharegrpService.queryList(bo);
        ExcelUtil.exportExcel(list, "共享组", PubDatasharegrpVo.class, response);
    }


    @Autowired
    private IPubDatasharegrpmService pubDatasharegrpmService;
    @Autowired
    private VEmpService vEmpService;
    /**
     * 获取共享组详细信息
     *
     * @param sharegrpid 主键
     */
    @SaCheckPermission("system:datashares:query")
    @GetMapping("/{sharegrpid}")
    public R<Map<String,Object>> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long sharegrpid) {

        PubDatasharegrpVo pubDatasharegrpVo = pubDatasharegrpService.queryById(sharegrpid);
        CommTools.clearStrBlankone(pubDatasharegrpVo);
        TableDataInfo<PubDatasharegrpmVo> res = null;
        if(ObjectUtil.equals(pubDatasharegrpVo.getDeptflag(), "0")){
            PageQuery pageQuery = new PageQuery();
            pageQuery.setPageNum(1);
            pageQuery.setPageSize(-1);
            //这个是手动创建的共享组，获取的是pub_datasharegrpm共享组成员的信息
            PubDatasharegrpBo bo = BeanUtil.toBean(pubDatasharegrpVo, PubDatasharegrpBo.class);
            res = pubDatasharegrpmService.emplistForgxzu(bo, pageQuery);

        } else if (ObjectUtil.equals(pubDatasharegrpVo.getDeptflag(), "1") && ObjectUtil.isNotEmpty(pubDatasharegrpVo.getDeptid())) {
            //这里是全部门的人员列表
            res =  pubDatasharegrpService.getListByDeptId(pubDatasharegrpVo);

        }
        HashMap<String, Object> resultMap = MapUtil.newHashMap();
        resultMap.put("sharegrp", pubDatasharegrpVo);
        resultMap.put("sharegrpm", res.getRows());

        return R.ok(resultMap);
    }

    /**
     * 新增共享组
     */
    @SaCheckPermission("system:datashares:add")
    @Log(title = "共享组", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<PubDatasharegrpBo> add(@RequestBody JSONObject params) {
        PubDatasharegrpBo resbo = pubDatasharegrpService.add(params);
        return R.ok(resbo);
    }

    /**
     * 修改共享组
     */
    @SaCheckPermission("system:datashares:edit")
    @Log(title = "共享组", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<PubDatasharegrpBo> edit(@RequestBody JSONObject params) {
        PubDatasharegrpBo bo = pubDatasharegrpService.edit(params);
        return R.ok(bo);
    }

    /**
     * 删除共享组
     *
     * @param sharegrpids 主键串
     */
    @SaCheckPermission("system:datashares:remove")
    @Log(title = "共享组", businessType = BusinessType.DELETE)
    @DeleteMapping("/{sharegrpids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] sharegrpids) {
        return toAjax(pubDatasharegrpService.deleteWithValidByIds(List.of(sharegrpids), true));
    }
}
