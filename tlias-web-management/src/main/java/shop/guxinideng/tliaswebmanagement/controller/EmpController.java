package shop.guxinideng.tliaswebmanagement.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import shop.guxinideng.tliaswebmanagement.pojo.Emp;
import shop.guxinideng.tliaswebmanagement.pojo.PageResult;
import shop.guxinideng.tliaswebmanagement.pojo.Result;
import shop.guxinideng.tliaswebmanagement.service.EmpService;

import java.time.LocalDate;

// 员工管理
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    // 条件分页查询
    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("分页查询: pageNum:{}, pageSize:{}, name:{}, gender:{}, begin:{}, end:{}",
                pageNum, pageSize, name, gender, begin, end);
        PageResult<Emp> pageResult = empService.page(pageNum, pageSize, name, gender, begin, end);
        return Result.success(pageResult);
    }

    // 99 节: 新增员工, 写在下面
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("插入：{}",emp.toString());
        empService.insertAll(emp);
        return Result.success();
    }

}
