package shop.guxinideng.tliaswebmanagement.service;

import shop.guxinideng.tliaswebmanagement.pojo.Emp;
import shop.guxinideng.tliaswebmanagement.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService {
    PageResult<Emp> page(Integer pageNum, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    // 99 节: 新增员工, 写在下面
    public void insertAll(Emp emp);
}
