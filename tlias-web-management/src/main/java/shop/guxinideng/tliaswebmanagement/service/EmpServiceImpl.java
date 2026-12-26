package shop.guxinideng.tliaswebmanagement.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.guxinideng.tliaswebmanagement.mapper.EmpExprMapper;
import shop.guxinideng.tliaswebmanagement.mapper.EmpLogMapper;
import shop.guxinideng.tliaswebmanagement.mapper.EmpMapper;
import shop.guxinideng.tliaswebmanagement.pojo.Emp;
import shop.guxinideng.tliaswebmanagement.pojo.EmpExpr;
import shop.guxinideng.tliaswebmanagement.pojo.EmpLog;
import shop.guxinideng.tliaswebmanagement.pojo.PageResult;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static java.lang.constant.ConstantDescs.NULL;

@Transactional(rollbackFor = Exception.class)
@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService  empLogService;

    @Override
    public PageResult<Emp> page(Integer pageNum, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
        PageHelper.startPage(pageNum, pageSize);
        List<Emp> empList = empMapper.findlist(name, gender, begin, end);
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    // 99 节: 新增员工, 写在下面
    @Override
    public void insertAll(Emp emp) {
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insertAll(emp);

            List<EmpExpr> exprList = emp.getExprList();
            if (exprList != null && !exprList.isEmpty()) {       // 3. 有经历才存
                for (EmpExpr expr : exprList) {                  // 2. 给每条经历填员工 id
                    expr.setEmpId(emp.getId());
                }
                empExprMapper.insertExper(exprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"添加用户"+emp);
            empLogService.insertLog(empLog);
        }
    }
}
