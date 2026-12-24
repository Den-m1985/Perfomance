package com.example;

import com.example.controller.MeasurementController;
import com.example.dto.MeasurementDto;
import com.example.entity.Measurement;
import com.example.service.MeasurementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.Instant;
import java.util.Arrays;

import static com.example.TestUtil.*;
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
public class MeasurementControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MeasurementService measurementServiceMock;

    @InjectMocks
    private MeasurementController testController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        this.mockMvc = MockMvcBuilders
                .standaloneSetup(testController)
                .build();
    }

    @Test
    public void shouldSaveNewMeasurement() throws Exception {
        Measurement measurement = TestUtil.createNewMeasurement();
        Measurement saved = TestUtil.createNewMeasurement();
        saved.setId(1L);
        saved.setDateTime(Instant.now());

        when(measurementServiceMock.save(any(Measurement.class))).thenReturn(saved);

        mockMvc.perform(post("/measurements")
                        .contentType(TestUtil.APPLICATION_JSON_UTF8)
                        .content(TestUtil.convertObjectToJsonBytes(measurement)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(TestUtil.APPLICATION_JSON_UTF8))
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.userId", is((int) USER_ID)))
                .andExpect(jsonPath("$.coldWater", is(COLD_WATER)))
                .andExpect(jsonPath("$.hotWater", is(HOT_WATER)))
                .andExpect(jsonPath("$.dateTime", notNullValue()));
    }

    @Test
    public void shouldReturnAllHistoryByUserId() throws Exception {
        Page<MeasurementDto> page = new PageImpl<>(
                Arrays.asList(new MeasurementDto(1L, 1L, 45.4, 45.2, 45.9, Instant.now()),
                        new MeasurementDto(2L, 1L, 45.4, 45.2, 45.9, Instant.now())),
                PageRequest.of(0, 100),
                2
        );
        when(measurementServiceMock.findByUserId(eq(USER_ID), any(Pageable.class)))
                .thenReturn(page);

        mockMvc.perform(get("/users/" + USER_ID + "/measurements"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(TestUtil.APPLICATION_JSON_UTF8))
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.totalElements", is(2)));
    }

    @Test
    public void shouldValidateRequest() throws Exception {
        Measurement measurement = TestUtil.createNewMeasurement();
        measurement.setUserId(null);

        mockMvc.perform(post("/measurements")
                        .contentType(TestUtil.APPLICATION_JSON_UTF8)
                        .content(TestUtil.convertObjectToJsonBytes(measurement)))
                .andExpect(status().is4xxClientError());
    }
}
