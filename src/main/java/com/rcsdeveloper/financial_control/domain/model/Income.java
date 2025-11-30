package com.rcsdeveloper.financial_control.domain.model;

import java.sql.Date;

public record Income(
    Long id,
    String name,
    Double amountSalary,
    Double amountVA,
    Double amountVR,
    Double amountOther,
    Date incialDate,
    Date finalDate
) {
}
