package com.courier.controller;

import com.courier.model.TrackingStatus;
import com.courier.service.TrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tracking")
@CrossOrigin(origins = "http://localhost:3000")
public class TrackingController {

    @Autowired
    private TrackingService trackingService;

    @GetMapping("/{id}")
    public TrackingStatus getTrackingStatus(@PathVariable String id) {
        return trackingService.getTrackingStatus(id);
    }
}
