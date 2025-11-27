package rao.congmou.service;

import rao.congmou.pojo.*;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    // List<Emp> getEmpList();

    // Long getEmpCount();

    // PageResult<Emp> getPage(Integer page, Integer pageSize);

    // PageResult<Emp> getPageHelper(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> getPageHelper(EmpQueryParam empQueryParam);

    /**
     * 新增员工
     * @param emp
     */
    void save(Emp emp);

    /**
     * 删除员工
     */
    void delete(List<Integer> ids);

    /**
     * 根据id查询员工详情
     * @param id
     * @return
     */
    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}
