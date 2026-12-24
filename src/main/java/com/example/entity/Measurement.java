package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.Objects;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "measurement", indexes = {@Index(columnList = "user_id", name = "measurement_user_id_index")})
public class Measurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "user_id", nullable = false)
    @NotNull(message = "UserId should not be empty")
    private Long userId;

    @Column(name = "gas", nullable = false)
    @NotNull(message = "Gas measurement should not be empty")
    @Positive(message = "Gas measurement should be positive")
    @Max(value = 1000, message = "Gas measurement should be less than 1000 q.m.")
    private Double gas;

    @Column(name = "cold_water", nullable = false)
    @NotNull(message = "Cold water measurement should not be empty")
    @Positive(message = "Cold water measurement should be positive")
    @Max(value = 1000, message = "Cold water measurement should be less than 1000 q.m.")
    private Double coldWater;

    @Column(name = "hot_water", nullable = false)
    @NotNull(message = "Hot water measurement should not be empty")
    @Positive(message = "Hot water measurement should be positive")
    @Max(value = 1000, message = "Gas measurement should be less than 1000 q.m.")
    private Double hotWater;

    @Column(name = "date_time", nullable = false)
    private Instant dateTime;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Measurement that)) return false;
        return Objects.equals(id, that.id) &&
                Objects.equals(userId, that.userId) &&
                Objects.equals(gas, that.gas) &&
                Objects.equals(coldWater, that.coldWater) &&
                Objects.equals(hotWater, that.hotWater) &&
                Objects.equals(dateTime, that.dateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, gas, coldWater, hotWater, dateTime);
    }
}
