package rao.congmou.service;

import rao.congmou.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    void deleteById(Integer id);

    void insert(Dept dept);

    Dept findDeptDetailById(Integer id);

    void update(Dept dept);
}
