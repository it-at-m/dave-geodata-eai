package de.muenchen.dave.geodataeai.api.controller.eai.trigger;

import de.muenchen.dave.geodataeai.api.controller.eai.trigger.request.TrafficMeasurementSite;
import de.muenchen.dave.geodataeai.api.controller.eai.trigger.response.Messtellenprofil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
public class EaiController {

    @PostMapping("trigger-retrieve-mapped-counting-date-from-service-provider")
    public ResponseEntity<Messtellenprofil> retrieveMappedCountingDateFromServiceProvider(
            @RequestBody @NotNull @Valid TrafficMeasurementSite trafficMeasurementSite) {
        // TODO: Definition of Response
        final var response = new Messtellenprofil();
        return ResponseEntity.ok(response);
    }

}
