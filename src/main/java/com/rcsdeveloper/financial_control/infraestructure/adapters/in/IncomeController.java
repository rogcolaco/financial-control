package com.rcsdeveloper.financial_control.infraestructure.adapters.in;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.rcsdeveloper.financial_control.application.ports.in.IncomeService;
import com.rcsdeveloper.financial_control.domain.model.Income;

@RestController
@RequestMapping("/incomes")
public class IncomeController {

    private final IncomeService IncomeService;

    public IncomeController(IncomeService IncomeService) {
        this.IncomeService = IncomeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Income createIncome(@RequestBody Income income) {
        return IncomeService.createIncome(income);
    }
    
}
