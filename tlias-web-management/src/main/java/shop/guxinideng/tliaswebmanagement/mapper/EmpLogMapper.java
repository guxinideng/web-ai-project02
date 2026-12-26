package shop.guxinideng.tliaswebmanagement.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import shop.guxinideng.tliaswebmanagement.pojo.EmpLog;

@Mapper
public interface EmpLogMapper {
    @Insert("insert into emp_log(operate_time, info) values (#{operateTime}, #{info})")
    void insert(EmpLog empLog);
}
