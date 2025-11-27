package com.rao.dao;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.rao.pojo.Department;
import com.rao.pojo.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {
    @Autowired
    private DepartmentDao departmentDao;
    private static Map<Integer, Employee> employeeMap = null;
    static {
        employeeMap = new HashMap<Integer, Employee>();
        employeeMap.put(1, new Employee(1, "饶从谋", "1041060542@qq.com", 1, new Department(102, "开发部")));
        employeeMap.put(2, new Employee(2, "张三", "A1041060542@qq.com", 0, new Department(101, "市场部")));
        employeeMap.put(3, new Employee(3, "李四", "B1041060542@qq.com", 1, new Department(103, "研发部")));
        employeeMap.put(4, new Employee(4, "王五", "C1041060542@qq.com", 0, new Department(104, "销售部")));
        employeeMap.put(5, new Employee(5, "赵六", "D1041060542@qq.com", 1, new Department(105, "后勤部")));
    }
    private static Integer initId = 6;
    // 增加一个员工
    public void addEmployee(Employee employee) {
        if(employee.getId() == null) {
            employee.setId(initId++);
        }
        employee.setDepartment(departmentDao.getDepartmentById(employee.getDepartment().getId()));
        employeeMap.put(employee.getId(), employee);
    }
    // 查询所有员工
    public Collection<Employee> getAllEmployee() {
        return employeeMap.values();
    }
    // 通过id查询员工
    public Employee getEmployeeById(Integer id) {
        return employeeMap.get(id);
    }
    // 删除某个员工
    public void deleteEmployee(Integer id) {
        employeeMap.remove(id);
    }
}
