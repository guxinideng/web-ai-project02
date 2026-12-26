package shop.guxinideng.tliaswebmanagement.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/** 员工操作日志：新增员工时记一条 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpLog {
    private Integer id;
    private LocalDateTime operateTime;
    private String info;
}
