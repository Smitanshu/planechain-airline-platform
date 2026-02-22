package com.planechain.platform.dto.Response;

import com.planechain.platform.dto.Request.AirshopRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Response {
    private AirshopRequest airshopRequest;
    private String tripType;
    private String apiOwner;
    private List<Offers> offers;

}


