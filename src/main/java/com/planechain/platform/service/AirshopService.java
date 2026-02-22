package com.planechain.platform.service;

import com.planechain.platform.dto.Request.AirshopRequest;
import com.planechain.platform.dto.Response.AirshopResponse;
import com.planechain.platform.dto.Response.Response;
import org.springframework.stereotype.Service;

@Service
public class AirshopService {


    public AirshopResponse mapAirShopResponse(AirshopRequest request) {
        AirshopResponse airshopResponse = new AirshopResponse();
        Response response = new Response();
        response.setAirshopRequest(request);
        response.setTripType("RT");
        response.setApiOwner("planechain.com");
        airshopResponse.setResponse(response);
        return airshopResponse;
    }
}
