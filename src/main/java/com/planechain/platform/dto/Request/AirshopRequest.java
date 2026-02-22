package com.planechain.platform.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AirshopRequest {

    private RequestData requestData;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    private static class RequestData {
        private String agencyId;
        private String agentId;
        private String tripType;

        private List<Ods> ods;


        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        private  static class  Ods {
            private String origin;
            private String destination;
            private String cabinPreference;
            private String preferenceLevel;
            private String date;
        }

        private Integer adults;
        private Integer children;
        private Integer infants;


    }
    List<String> airlineCode;
}
