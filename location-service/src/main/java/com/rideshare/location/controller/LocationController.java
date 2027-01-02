package com.rideshare.location.controller;

import com.rideshare.location.dto.DriverLocationRequest;
import com.rideshare.location.dto.NearByDriverResponse;
import com.rideshare.location.service.LocationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/locations")
@Slf4j
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    // driver phone calls this every 3 seconds
    @PostMapping("/drivers/update")
    public ResponseEntity<String> updateDriverLocation(
            @RequestBody DriverLocationRequest request) {

        locationService.updateDriverLocation(request);
        return ResponseEntity.ok("Driver location updated successfully");

    }

    // matching service calls this when ride is requested
    @GetMapping("/drivers/nearby")
    public ResponseEntity<List<NearByDriverResponse>> getNearByDriver(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "5.0") double radiusInKm) {

        return ResponseEntity.ok(locationService.findNearByDrivers(latitude, longitude, radiusInKm));
    }

    // called when driver goes offline
    @DeleteMapping("/driver/{driverId}")
    public ResponseEntity<String> removeDriver(@PathVariable String driverId) {
        locationService.removeDriver(driverId);
        return ResponseEntity.ok("Driver removed successfully");
    }

}
