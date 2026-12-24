package com.example;

import com.example.dto.MeasurementDto;
import com.example.entity.Measurement;
import com.example.service.MeasurementServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import static com.example.TestUtil.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class MeasurementServiceTests {

    @Autowired
    private MeasurementServiceImpl service;

    @Test
    public void shouldSaveNewMeasurement() {
        Measurement newMeasurement = TestUtil.createNewMeasurement();

        Measurement measurement = service.save(newMeasurement);
        assertTrue(measurement.getUserId().equals(USER_ID)
                && measurement.getGas().equals(GAS)
                && measurement.getColdWater().equals(COLD_WATER)
                && measurement.getHotWater().equals(HOT_WATER)
                && measurement.getDateTime() != null);
    }

    @Test
    public void shouldFindByUserId() {
        Page<MeasurementDto> retrievedPage = service.findByUserId(
                USER_ID,
                PageRequest.of(0, 100, Sort.by("dateTime").descending())
        );
        assertTrue(retrievedPage != null && retrievedPage.getContent().size() == 1);

        MeasurementDto retrieved = retrievedPage.getContent().get(0);
        assertTrue(retrieved.userId().equals(USER_ID)
                && retrieved.gas().equals(GAS)
                && retrieved.coldWater().equals(COLD_WATER)
                && retrieved.hotWater().equals(HOT_WATER)
                && retrieved.dateTime() != null);
    }
}
