package shop.guxinideng.tliaswebmanagement.controller;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import shop.guxinideng.tliaswebmanagement.pojo.Dept;
import shop.guxinideng.tliaswebmanagement.pojo.Result;
import shop.guxinideng.tliaswebmanagement.service.DeptService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;
//    查询全部部门
    @GetMapping
    public Result list(){
        log.info("查询全部部门");
        List<Dept> deptlist = deptService.list();
        return Result.success(deptlist);
    }

//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam("id") Integer idByte){
//        System.out.println("删除ID："+idByte);
//        return Result.success();
//    }
//    删除部门
    @DeleteMapping
    public Result delete(Integer id){
        log.info("删除部门，id：{}", id);
        deptService.deptDelete(id);
        return Result.success();
    }
//    增加部门
    @PostMapping
    public Result add(@RequestBody Dept dept){
        deptService.deptAdd(dept);
        log.info("新增部门：{}", dept);
        return Result.success();
    }
//    查询id信息
    @GetMapping("/{id}")
    public Result findAll(@PathVariable Integer id){
        log.info("根据id查询部门，id：{}", id);
        return Result.success(deptService.deptElect(id));
    }
//    修改部门信息
    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改部门：{}", dept);
        deptService.deptUpdate(dept);
        return  Result.success();
    }

    
}
