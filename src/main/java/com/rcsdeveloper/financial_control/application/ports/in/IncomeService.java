package com.rcsdeveloper.financial_control.application.ports.in;

import com.rcsdeveloper.financial_control.domain.model.Income;

public interface IncomeService {
    
    Income createIncome(Income income);
}
