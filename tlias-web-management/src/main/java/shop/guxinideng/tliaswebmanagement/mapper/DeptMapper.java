package shop.guxinideng.tliaswebmanagement.mapper;

import org.apache.ibatis.annotations.*;
import shop.guxinideng.tliaswebmanagement.pojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Select("SELECT id, name, create_time, update_time FROM dept order by update_time desc")
    public List<Dept> findall();
    @Delete("DELETE FROM dept WHERE id = #{id}")
    public void deptDelete(Integer id);
    @Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    public void deptAdd(Dept dept);
    @Select("SELECT id, name, create_time, update_time FROM dept where id = #{id}")
    public Dept deptElect(Integer id);
    @Update("UPDATE dept SET name = #{name},update_time = #{updateTime} WHERE id = #{id}")
    public void deptUpdate(Dept dept);
}
