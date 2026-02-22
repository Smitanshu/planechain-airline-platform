package com.planechain.platform.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FareDetail {

    private Price price;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Price {

        private TotalFare totalFare;
private TotalTax totalTax;

    }

}
