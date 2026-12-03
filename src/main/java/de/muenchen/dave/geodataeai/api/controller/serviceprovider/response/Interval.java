package de.muenchen.dave.geodataeai.api.controller.serviceprovider.response;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class Interval {

    @NotNull
    private LocalDateTime start;

    private Integer pedestrian;
    private Integer bike;

    private Integer scooter;

    // ...

    private Integer other;
}
