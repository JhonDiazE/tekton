package com.lostsys.sample.hexagonal.application.port.output;

import com.lostsys.sample.hexagonal.domain.model.CallHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CallHistoryRepositoryPort {
    void save(CallHistory callHistory);
    Page<CallHistory> findAll(Pageable pageable);
}
