package com.planechain.platform.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Offers {

    private String offerId;
    private String validatingCarrier;
    private BigDecimal totalPrice;
    private String currency;
    private List<OD> ods;


    private List<OfferItems> offerItems;


}
