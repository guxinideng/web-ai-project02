package shop.guxinideng.tliaswebmanagement.service;

import shop.guxinideng.tliaswebmanagement.pojo.Dept;

import java.util.List;

public interface DeptService {
    public List<Dept> list();
    public void deptDelete(Integer id);
    public void deptAdd(Dept dept);
    public Dept deptElect(Integer id);
    public void deptUpdate(Dept dept);
}

