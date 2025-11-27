package com.rao.dao;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.rao.pojo.Department;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentDao {
    private static Map<Integer, Department> departmentMap = null;
    static {
        departmentMap = new HashMap<Integer, Department>();
        departmentMap.put(101, new Department(101, "市场部"));
        departmentMap.put(102, new Department(102, "开发部"));
        departmentMap.put(103, new Department(103, "研发部"));
        departmentMap.put(104, new Department(104, "销售部"));
        departmentMap.put(105, new Department(105, "后勤部"));
    }
    // 获取所有部门
    public Collection<Department> getDepartments() {
        return departmentMap.values();
    }
    // 通过id获取某个部门
    public Department getDepartmentById(Integer id) {
        return departmentMap.get(id);
    }
}
