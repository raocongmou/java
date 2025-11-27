package rao.congmou.mapper;

import org.apache.ibatis.annotations.*;
import rao.congmou.pojo.Emp;
import rao.congmou.pojo.EmpQueryParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 员工信息
 */
@Mapper
public interface EmpMapper {
    // List<Emp> getEmpList();

    /**
     * 查询总的记录数
     * @return
     */
    // public Long getErpCount();

    /**
     * 查询分页数据
     * @param start
     * @param pageSize
     * @return
     */
    // public List<Emp> getPage(Integer start, Integer pageSize);

    /**
     * PageHelper
     * @return
     */
    // @Select("select emp.*, dept.name deptName from emp left join dept on dept_id = dept.id order by update_time desc")
    public List<Emp> getPageHelper(EmpQueryParam empQueryParam);

    // 将保存到数据库的主键返回到emp对象的id属性中
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Emp emp);

    /**
     * 删除员工
     */
    void delete(List<Integer> ids);

    /**
     * 根据员工id查询员工信息
     * @param id
     * @return
     */
    Emp getById(Integer id);

    void update(Emp emp);

    /**
     * 统计员工职位数据
     * @return
     */
    @MapKey("pos")
    List<Map<String, Object>> countEmpJobData();

    @MapKey("name")
    List<String> countEmpGenderData();

    Emp selectByUsernameAndPassword(Emp emp);
}
