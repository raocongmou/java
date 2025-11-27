package com.rao.controller;

import java.util.Collection;

import com.rao.dao.DepartmentDao;
import com.rao.dao.EmployeeDao;
import com.rao.pojo.Department;
import com.rao.pojo.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeDao employeeDao;
    @Autowired
    private DepartmentDao departmentDao;

    // 用户查找(所有)
    @RequestMapping("/emp")
    public String getEmployeeList(Model model) {
        Collection<Employee> employees = employeeDao.getAllEmployee();

        model.addAttribute("employeeList", employees);
        model.addAttribute("active", "list.html");
        return "/employee/list.html";
    }
    @GetMapping("/empl")
    public String jumpFormPage(Model model) {
        Collection<Department> departments = departmentDao.getDepartments();
        model.addAttribute("departments", departments);
        return "/employee/listForm.html";
    }
    @PostMapping("/empl")
    public String addEmployee(Employee employee, Model model) {
        // 新增的逻辑
        employeeDao.addEmployee(employee);
        model.addAttribute("success", "保存成功！");
        return "redirect:/emp";
    }
    @GetMapping("/empl/update/{id}")
    public String jumpFormUpdatePage(@PathVariable("id") Integer id, Model model) {
        Employee employee = employeeDao.getEmployeeById(id);
        model.addAttribute("employee", employee);
        Collection<Department> departments = departmentDao.getDepartments();
        model.addAttribute("departments", departments);
        return "/employee/update.html";
    }
    @PostMapping("/empl/update")
    public String updateEmployee(Employee employee) {
        // 新增的逻辑
        employeeDao.addEmployee(employee);
        return "redirect:/emp";
    }
    @GetMapping("/empl/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Integer id) {
        employeeDao.deleteEmployee(id);
        return "redirect:/emp";
    }
}

