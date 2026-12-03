package de.muenchen.dave.geodataeai.api.controller.eai.trigger.request;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class TrafficMovement {

    @NotEmpty
    private String id;

    @NotNull
    private UUID idBewegungsbeziehung;

}
