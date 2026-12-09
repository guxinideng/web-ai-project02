package shop.guxinideng.tliaswebmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import shop.guxinideng.tliaswebmanagement.mapper.EmpMapper;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

}
