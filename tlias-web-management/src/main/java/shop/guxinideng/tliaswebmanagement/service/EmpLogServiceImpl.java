package shop.guxinideng.tliaswebmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shop.guxinideng.tliaswebmanagement.mapper.EmpLogMapper;
import shop.guxinideng.tliaswebmanagement.pojo.EmpLog;

@Service
public class EmpLogServiceImpl implements EmpLogService {
    @Autowired
    private EmpLogMapper empLogMapper;

    @Override
    public void insertLog(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
