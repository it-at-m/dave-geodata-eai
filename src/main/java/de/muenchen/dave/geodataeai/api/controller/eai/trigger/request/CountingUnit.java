package de.muenchen.dave.geodataeai.api.controller.eai.trigger.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CountingUnit {

    @NotEmpty
    private String id;

    @NotNull
    @Valid
    private List<@NotNull @Valid TrafficMovement> trafficMovements;

}
