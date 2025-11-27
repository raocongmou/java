package com.project.etp.hongye.controller;

import com.project.etp.hongye.service.BusinessTripService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.BusinessTripDetailVo;
import com.project.etp.hongye.vo.BusinessTripVo;
import com.project.etp.hongye.vo.qo.list.BusinessTripListQo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:11
 * @Description: TODO
 * @Version 1.0
 ***/
@RestController
@RequestMapping("/businessTrip")
public class EpBusinessTripController extends BaseController {

    private final BusinessTripService businessTripService;

    public EpBusinessTripController(BusinessTripService businessTripService) {
        this.businessTripService = businessTripService;
    }

    /**
     * 获取所有的出差申请单
     *
     * @param listQo
     * @return
     */
    @PostMapping("/list")
    public @ResponseBody
    AjaxResult<List<BusinessTripVo>> list(@RequestBody BusinessTripListQo listQo) {
        listQo.setUserNo(getUserNo());
        return businessTripService.list(listQo);
    }

    /**
     * 保存一个 出差申请
     *
     * @param businessTripDetailVo
     * @return
     */
    @PostMapping("/save")
    public @ResponseBody
    AjaxResult<String> save(@RequestBody BusinessTripDetailVo businessTripDetailVo) {
        businessTripDetailVo.setCreator(getUserNo());
        return businessTripService.save(businessTripDetailVo);
    }


}
