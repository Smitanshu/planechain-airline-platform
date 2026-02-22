package com.planechain.platform.dto.Response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OD {
    private String odKey;
    private String rbdCode;
    private String cabinType;
    private String fareBasisCode;
    private String segmentId;
    private String origin;
    private String destination;
    private String originAirportName;
    private String destinationAirportName;
    private String departureDate;
    private String departureTime;
    private String arrivalTime;
    private String journeyTime;
    private String equipment;
    private String flightNumber;
    private String marketingCarrierName;
    private String marketingCarrierCode;
    private Integer changeOfDay;

}
