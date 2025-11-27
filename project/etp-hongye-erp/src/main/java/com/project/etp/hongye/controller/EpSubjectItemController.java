package com.project.etp.hongye.controller;

import com.project.etp.hongye.service.EpSubjectItemService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.vo.EpSubjectVo;
import org.springframework.web.bind.annotation.*;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:57
 * @Description: 费用科目
 * @Version 1.0
 ***/
@RestController
@RequestMapping("/epSubjectItem")
public class EpSubjectItemController extends BaseController {

    private final EpSubjectItemService epSubjectItemService;

    public EpSubjectItemController(EpSubjectItemService epSubjectItemService) {
        this.epSubjectItemService = epSubjectItemService;
    }

    @GetMapping("/listTree")
    public @ResponseBody
    AjaxResult listTree() {
        epSubjectItemService.checkUser(getUserNo());
        return epSubjectItemService.listTree();
    }

    @PostMapping("/save")
    public @ResponseBody
    AjaxResult save(@RequestBody EpSubjectVo epSubjectVo) {
        return epSubjectItemService.save(getUserNo(), epSubjectVo);
    }

}
