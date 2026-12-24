package com.example.dto;

import java.time.Instant;

public record MeasurementDto(
        Long id,
        Long userId,
        Double gas,
        Double coldWater,
        Double hotWater,
        Instant dateTime
) {
}
