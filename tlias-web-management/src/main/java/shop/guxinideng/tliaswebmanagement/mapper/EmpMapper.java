package shop.guxinideng.tliaswebmanagement.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import shop.guxinideng.tliaswebmanagement.pojo.Emp;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
    // SQL 在 resources 下的 EmpMapper.xml
    List<Emp> findlist(String name, Integer gender, LocalDate begin, LocalDate end);

    // 99 节: 新增员工, 写在下面
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp (username,name,gender,phone,job,salary,image,entry_date,dept_id,create_time,update_time) values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insertAll(Emp emp);
}
