package com.planechain.platform.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaggageAllowances {
    private String baggageAllowanceId;
    private String ptc;
    private String category;
    private List<Weight> weight;
    private List<String> segmentRefId;

}
