package rao.congmou.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import rao.congmou.mapper.EmpExprMapper;
import rao.congmou.mapper.EmpMapper;
import rao.congmou.pojo.*;
import rao.congmou.service.EmpLogService;
import rao.congmou.service.EmpService;
import rao.congmou.pojo.LoginInfo;
import rao.congmou.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
@Slf4j
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;

    // @Override
    // public List<Emp> getEmpList() {
    //     return empMapper.getEmpList();
    // }
    //
    // @Override
    // public Long getEmpCount() {
    //     return empMapper.getErpCount();
    // }

    // @Override
    // public PageResult<Emp> getPage(Integer page, Integer pageSize) {
    //     Long total = empMapper.getErpCount();
    //     Integer start = (page - 1) * pageSize;
    //     List<Emp> rows = empMapper.getPage(start, pageSize);
    //     return new PageResult<>(total, rows);
    // }

    /**
     * PageHelper
     *
     * @return
     */
    // @Override
    // public PageResult<Emp> getPageHelper(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
    //     // 1.设置分页参数(PageHelper)
    //     PageHelper.startPage(page, pageSize);
    //
    //     // 2.执行查询
    //     List<Emp> empList = empMapper.getPageHelper(name, gender, begin, end);
    //
    //     // 3.解析查询结果，封装数据
    //     Page<Emp> p = (Page<Emp>)empList;
    //     return new PageResult<Emp>(p.getTotal(), p.getResult());
    // }
    @Override
    public PageResult<Emp> getPageHelper(EmpQueryParam empQueryParam) {
        // 1.设置分页参数(PageHelper)
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        // 2.执行查询
        List<Emp> empList = empMapper.getPageHelper(empQueryParam);

        // 3.解析查询结果，封装数据
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    // 开启事务
    @Transactional
    @Override
    public void save(Emp emp) {
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);
            int i = 1 / 0;
            List<EmpExpr> exprList = emp.getExprList();
            // CollectionUtils.isEmpty(List) 判断一个集合是否为空
            if (!CollectionUtils.isEmpty(exprList)) {
                // 遍历
                exprList.forEach(expr -> {
                    expr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            // 记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工:" + emp);
            empLogService.insertLog(empLog);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
        empExprMapper.delete(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        // 根据ID修改员工的基本信息
        empMapper.update(emp);

        // 根据员工ID删除数据库原有的工作经历信息
        empExprMapper.delete(List.of(emp.getId()));

        // 添加这个员工新的工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(expr -> {
                expr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public LoginInfo login(Emp emp) {
        // 调用mapper接口，根据用户名和密码查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        // 判断：判断是否存在这个员工，如果存在，组装登录成功信息
        if(e != null) {
            log.info("登录成功，员工信息:{}", e);
            HashMap<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String token = JwtUtils.generateToken(claims);
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), token);
        }
        // 不存在，返回null
        return null;
    }
}
