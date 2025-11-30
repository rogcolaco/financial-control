package com.rcsdeveloper.financial_control.application.services;

import org.springframework.stereotype.Service;

import com.rcsdeveloper.financial_control.application.ports.in.IncomeService;
import com.rcsdeveloper.financial_control.domain.model.Income;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class IncomeServiceImp implements IncomeService {
    
    @Override
    public Income createIncome(Income income) {
        log.info("Creating income: {}", income);
        return income;
    }
    
}
