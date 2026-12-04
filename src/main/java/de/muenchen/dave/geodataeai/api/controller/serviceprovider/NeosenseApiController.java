package de.muenchen.dave.geodataeai.api.controller.serviceprovider;

import de.muenchen.dave.geodataeai.api.controller.serviceprovider.response.TrafficMeasurementSite;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
//@RestController
public class NeosenseApiController {

    //@GetMapping("the-url-for-interval-data-from-traffic-measurement-site")
    public ResponseEntity<TrafficMeasurementSite> getIntervalDataForTrafficMeasurementSite(
            @RequestParam(value = "traffic-measurement-site-id", required = true) @NotEmpty final String trafficMeasurementSiteId,
            @RequestParam(value = "from", required = true) @NotNull final LocalDateTime from,
            @RequestParam(value = "to", required = true) @NotNull final LocalDateTime to) {
        final var measurementSite = new TrafficMeasurementSite();
        return ResponseEntity.ok(measurementSite);
    }

}
