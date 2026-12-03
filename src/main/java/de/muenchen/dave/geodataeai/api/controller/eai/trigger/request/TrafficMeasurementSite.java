package de.muenchen.dave.geodataeai.api.controller.eai.trigger.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class TrafficMeasurementSite {

    @NotEmpty
    private String id;

    @NotNull
    private UUID idMessstellenprofil;

    @NotNull
    private LocalDateTime start;

    @NotNull
    private LocalDateTime end;

    @NotEmpty
    @Valid
    private List<@NotNull @Valid CountingUnit> countingUnits;
}
