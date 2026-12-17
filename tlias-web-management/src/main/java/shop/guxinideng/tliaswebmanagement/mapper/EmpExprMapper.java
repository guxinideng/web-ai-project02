package shop.guxinideng.tliaswebmanagement.mapper;

import org.apache.ibatis.annotations.Mapper;
import shop.guxinideng.tliaswebmanagement.pojo.Emp;
import shop.guxinideng.tliaswebmanagement.pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    public void insertExper(List<EmpExpr> empExprList);
}
