package com.example.service;

import com.example.dto.MeasurementDto;
import com.example.entity.Measurement;
import com.example.repository.MeasurementRepository;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@AllArgsConstructor
public class MeasurementServiceImpl implements MeasurementService {

    private final MeasurementRepository repository;

    @Transactional
    public Measurement save(Measurement measurement) {
        measurement.setDateTime(Instant.now());
        return repository.save(measurement);
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "measurements", key = "#userId + ':' + #pageable.pageNumber + ':' + #pageable.pageSize")
    public Page<MeasurementDto> findByUserId(Long userId, Pageable pageable) {
        return repository.findByUserId(userId, pageable)
                .map(this::toDto);
    }

    private MeasurementDto toDto(Measurement m) {
        return new MeasurementDto(
                m.getId(),
                m.getUserId(),
                m.getGas(),
                m.getColdWater(),
                m.getHotWater(),
                m.getDateTime()
        );
    }
}
