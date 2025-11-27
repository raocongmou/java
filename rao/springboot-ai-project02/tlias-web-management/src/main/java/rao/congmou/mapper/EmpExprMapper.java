package rao.congmou.mapper;

import org.apache.ibatis.annotations.Mapper;
import rao.congmou.pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    /**
     * 批量保存员工工作经历信息
     * @param exprList
     */
    void insertBatch(List<EmpExpr> exprList);

    void delete(List<Integer> ids);
}
