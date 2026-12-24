package com.example;

import com.example.entity.Measurement;
import org.springframework.http.MediaType;
import tools.jackson.databind.ObjectMapper;

public class TestUtil {

    public static final MediaType APPLICATION_JSON_UTF8 = new MediaType(
            MediaType.APPLICATION_JSON.getType(),
            MediaType.APPLICATION_JSON.getSubtype());
//            Charset.forName("utf8"));

    public static final long USER_ID = 17;
    public static final double GAS = 10.5;
    public static final double COLD_WATER = 20.0;
    public static final double HOT_WATER = 13.7;

    public static byte[] convertObjectToJsonBytes(Object object) {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsBytes(object);
    }

    public static Measurement createNewMeasurement() {
        Measurement newMeasurement = new Measurement();
        newMeasurement.setUserId(USER_ID);
        newMeasurement.setGas(GAS);
        newMeasurement.setColdWater(COLD_WATER);
        newMeasurement.setHotWater(HOT_WATER);
        return newMeasurement;
    }
}
