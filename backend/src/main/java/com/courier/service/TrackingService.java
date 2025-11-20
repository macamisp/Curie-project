package com.courier.service;

import com.courier.model.Shipment;
import com.courier.model.TrackingStatus;
import com.courier.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Arrays;

@Service
public class TrackingService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    public TrackingStatus getTrackingStatus(String trackingId) {
        Shipment shipment = shipmentRepository.findByTrackingId(trackingId)
                .orElseGet(() -> createMockShipment(trackingId));

        TrackingStatus status = new TrackingStatus();
        status.setTrackingId(shipment.getTrackingId());
        status.setCurrentStatus(shipment.getCurrentStatus());
        status.setLocation(shipment.getCurrentLocation());
        status.setEstimatedDelivery(shipment.getEstimatedDelivery());

        status.setHistory(Arrays.asList(
                new TrackingStatus.TrackingEvent("10:00 AM", "Out for Delivery", "New York, NY"),
                new TrackingStatus.TrackingEvent("06:30 AM", "Arrived at Facility", "New York, NY"),
                new TrackingStatus.TrackingEvent("Yesterday", "Departed from Hub", "Chicago, IL")));

        return status;
    }

    private Shipment createMockShipment(String trackingId) {
        Shipment shipment = new Shipment();
        shipment.setTrackingId(trackingId);
        shipment.setCurrentStatus("In Transit");
        shipment.setCurrentLocation("New York Distribution Center");
        shipment.setEstimatedDelivery("Today, 2:00 PM");
        shipment.setOriginAddress("Chicago, IL");
        shipment.setDestinationAddress("New York, NY");
        return shipmentRepository.save(shipment);
    }
}
