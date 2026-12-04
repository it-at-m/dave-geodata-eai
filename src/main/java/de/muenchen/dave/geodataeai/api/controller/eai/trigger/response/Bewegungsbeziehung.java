package de.muenchen.dave.geodataeai.api.controller.eai.trigger.response;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class Bewegungsbeziehung {

    @NotNull
    private UUID id;

    @NotEmpty
    private List<@NotNull @Valid Zeitintervall> zeitintervalle;
}
