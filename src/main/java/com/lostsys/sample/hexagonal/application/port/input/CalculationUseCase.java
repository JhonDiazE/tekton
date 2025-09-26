package com.lostsys.sample.hexagonal.application.port.input;

import com.lostsys.sample.hexagonal.domain.model.CallHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CalculationUseCase {
    double sumAndApplyPercentage(double num1, double num2) ;
    Page<CallHistory> getHistory(Pageable pageable);
}
