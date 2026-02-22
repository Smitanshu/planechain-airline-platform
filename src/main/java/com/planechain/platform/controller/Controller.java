package com.planechain.platform.controller;


import com.planechain.platform.dto.Request.AirshopRequest;
import com.planechain.platform.dto.Response.AirshopResponse;
import com.planechain.platform.service.AirshopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/planechain/com")
public class Controller {

    @Autowired
    private final AirshopService airshopService;

    public Controller(AirshopService airshopService) {
        this.airshopService = airshopService;

    }


    @RequestMapping("/status")
    public String getStatus() {
        return "Application is running";
    }

    @PostMapping("/airshop")
    public ResponseEntity<AirshopResponse> shop(@RequestBody AirshopRequest request) {

        AirshopResponse airshopResponse = airshopService.mapAirShopResponse(request);

        if (airshopResponse != null
                &&
                airshopResponse.getResponse() != null) {
            return new ResponseEntity<>(airshopResponse, HttpStatus.OK);
        }
        return new ResponseEntity<>(airshopResponse, HttpStatus.NO_CONTENT);
    }

    @GetMapping("/airshopx")
    public String shopx() {


        return "Calling the xml request";
    }


}
