package rao.congmou.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import rao.congmou.pojo.Dept;

import java.util.List;

@Mapper
@Repository
public interface DeptMapper {

    // @Results({
    //     @Result(column = "create_time", property = "createTime"),
    //     @Result(column = "update_time", property = "updateTime")
    // })
    // @Select("select id, name, create_time, update_time from dept order by  update_time desc")
    List<Dept> findAll();

    void deleteById(Integer id);

    void insert(Dept dept);

    Dept findDeptDetailById(Integer id);

    void update(Dept dept);
}
