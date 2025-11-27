package rao.congmou.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import rao.congmou.anno.Log;
import rao.congmou.pojo.Dept;
import rao.congmou.pojo.Result;
import rao.congmou.service.DeptService;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list() {
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /**
     * 通过id删除部门
     *
     * @param httpServletRequest
     * @return
     */
    // @DeleteMapping("/depts")
    // public Result delete(HttpServletRequest httpServletRequest) {
    //     String idStr = httpServletRequest.getParameter("id");
    //     Integer id = Integer.parseInt(idStr);
    //     System.out.println("删除部门成功:" + id);
    //     return Result.success();
    // }

    @Log
    @DeleteMapping
    public Result delete(@RequestParam Integer id) {
        System.out.println("删除部门成功:" + id);
        deptService.deleteById(id);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result insert(@RequestBody Dept dept) {
        deptService.insert(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getDeptDetailById(@PathVariable Integer id) {
        Dept dept = deptService.findDeptDetailById(id);
        return Result.success(dept);
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        deptService.update(dept);
        return Result.success();
    }
}
