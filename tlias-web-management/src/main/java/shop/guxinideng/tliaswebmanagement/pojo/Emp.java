package shop.guxinideng.tliaswebmanagement.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Emp {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer gender;        // 1 男, 2 女
    private String phone;
    private Integer job;           // 1 班主任, 2 讲师, 3 学工主管, 4 教研主管, 5 咨询师
    private Integer salary;
    private String image;
    private LocalDate entryDate;
    private Integer deptId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 下面两个不是 emp 表里的列, 后面课程会用到
    private String deptName;           // 部门名称(分页查询时连 dept 表拿)
    private List<EmpExpr> exprList;    // 工作经历(新增员工时用)
}
