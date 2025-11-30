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

        validateIncome(income);

        validateIncomeDate(income);

        if(income == null) {
            throw new IllegalArgumentException("Income cannot be null");
        }

        log.info("Creating income: {}", income);
        return income;
    }

    private void validateIncome(Income income) {
        if (income.amountSalary() < 0 || income.amountVA() < 0 || income.amountVR() < 0 || income.amountOther() < 0) {
            throw new IllegalArgumentException("Income amounts cannot be negative");
        }
    }

    private void validateIncomeDate(Income income) {

        if (income.finalDate() != null) {
            
            if (income.finalDate().before(income.incialDate())) {
                throw new IllegalArgumentException("Final date cannot be before initial date");
            }
            
            throw new IllegalArgumentException("You cannot set a final date for a new income");
        }


        if (income.incialDate() == null) {
            throw new IllegalArgumentException("Income dates cannot be null");
        }
    }
    
}
