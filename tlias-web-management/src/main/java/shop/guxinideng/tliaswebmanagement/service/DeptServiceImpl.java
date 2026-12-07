package shop.guxinideng.tliaswebmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shop.guxinideng.tliaswebmanagement.mapper.DeptMapper;
import shop.guxinideng.tliaswebmanagement.pojo.Dept;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public List<Dept> list(){
        return deptMapper.findall();
    }
    @Override
    public void deptDelete(Integer id){
        deptMapper.deptDelete(id);
    }
    @Override
    public void deptAdd(Dept dept){
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.deptAdd(dept);
    }
    @Override
    public Dept deptElect(Integer id){
        return deptMapper.deptElect(id);
    }
    @Override
    public void deptUpdate(Dept dept){
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.deptUpdate(dept);
    }


}
