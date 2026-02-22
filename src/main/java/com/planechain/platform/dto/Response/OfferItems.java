package com.planechain.platform.dto.Response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OfferItems {

    private String offerItemId;
    private String ptc;
    private List<String> passengerRefs;
    private BigDecimal totalPrice;
    private List<FareDetail>fareDetail;
    private List<BaggageAllowances> baggageAllowances;



}
