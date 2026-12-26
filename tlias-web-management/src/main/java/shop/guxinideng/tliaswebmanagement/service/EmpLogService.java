package shop.guxinideng.tliaswebmanagement.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import shop.guxinideng.tliaswebmanagement.pojo.EmpLog;
@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public interface EmpLogService {
    void insertLog(EmpLog empLog);
}
