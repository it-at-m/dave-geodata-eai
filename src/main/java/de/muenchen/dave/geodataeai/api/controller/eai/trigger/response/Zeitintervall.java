package de.muenchen.dave.geodataeai.api.controller.eai.trigger.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Zeitintervall {

    private LocalDateTime startUhrzeit;

    private LocalDateTime endeUhrzeit;

    private Boolean valid;

    private Integer pkw;

    private Integer lkw;

    private Integer lastzuege;

    private Integer busse;

    private Integer kraftraeder;

    private Integer fahrradfahrer;

    private Integer fussgaenger;

    // ...
}
