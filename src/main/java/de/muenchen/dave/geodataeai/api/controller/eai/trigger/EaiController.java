package de.muenchen.dave.geodataeai.api.controller.eai.trigger;

import de.muenchen.dave.geodataeai.api.controller.serviceprovider.TrafficMeasurementSite;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
public class EaiController {

    @PostMapping("trigger-retrieve-mapped-counting-date-from-service-provider")
    public ResponseEntity<TrafficMeasurementSite> retrieveMappedCountingDateFromServiceProvider() {
        final var measurementSite = new TrafficMeasurementSite();
        return ResponseEntity.ok(measurementSite);
    }

}
