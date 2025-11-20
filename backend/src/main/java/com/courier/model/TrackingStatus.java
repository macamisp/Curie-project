package com.courier.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingStatus {
    private String trackingId;
    private String currentStatus;
    private String location;
    private String estimatedDelivery;
    private List<TrackingEvent> history;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TrackingEvent {
        private String time;
        private String event;
        private String location;
    }
}
