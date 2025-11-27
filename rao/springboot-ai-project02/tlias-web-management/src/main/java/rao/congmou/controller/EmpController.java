package rao.congmou.controller;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.javassist.expr.Expr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import rao.congmou.pojo.*;
import rao.congmou.service.EmpService;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * 员工管理
 */
@RestController
@Slf4j
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    // @GetMapping
    // public Result getEmpList(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize, String name, Integer gender, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin, @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
    //     // 获取total总页码
    //     return Result.success(empService.getPageHelper(page, pageSize, name, gender, begin, end));
    // }

    @GetMapping
    public Result getEmpList(EmpQueryParam empQueryParam) {
        // 获取total总页码
        log.info("分页查询:{}", empQueryParam);
        PageResult<Emp> pageResult = empService.getPageHelper(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("新增员工:{}", emp.toString());
        empService.save(emp);
        return Result.success();
    }

    /**
     * 删除员工
     * @return
     */
    // @DeleteMapping
    // public Result delete(Integer[] ids) {
    //     log.info("删除员工:{}", ids);
    //     // log.info("删除员工:{}", Arrays.toString(ids));
    //     return Result.success();
    // }

    /**
     * 删除员工 封装到List集合当中
     * 不能省略@RequestParam
     * @return
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工:{}", ids);
        // log.info("删除员工:{}", Arrays.toString(ids));
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("用户ID:{}", id);
        Emp emp = empService.getInfo(id);
        log.info("用户信息:{}", emp);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("员工信息:{}", emp);
        empService.update(emp);
        return Result.success();
    }
}
