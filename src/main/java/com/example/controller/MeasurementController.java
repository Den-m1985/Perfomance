package com.example.controller;

import com.example.dto.MeasurementDto;
import com.example.entity.Measurement;
import com.example.service.MeasurementService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@AllArgsConstructor
public class MeasurementController {

    private final MeasurementService service;

    @PostMapping(value = "/measurements", produces = "application/json")
    public Measurement saveNewMeasurement(@Valid @RequestBody Measurement measurement) {
        return service.save(measurement);
    }

    @GetMapping(value = "/users/{userId}/measurements", produces = "application/json")
    public Page<MeasurementDto> getAllByUserId(
            @Valid @PathVariable Long userId,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "100") @Min(1) @Max(1000) int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("dateTime").descending());
        return service.findByUserId(userId, pageable);
    }
}
