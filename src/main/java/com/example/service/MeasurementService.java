package com.example.service;

import com.example.dto.MeasurementDto;
import com.example.entity.Measurement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MeasurementService {

    Measurement save(Measurement measurement);

    Page<MeasurementDto> findByUserId(Long userId, Pageable pageable);
}
