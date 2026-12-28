
package com.shuvora.request;

import com.shuvora.entity.HomeCategory;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateDealRequest {

    @NotNull(message = "Deal ID is required")
    private Long dealId;

    private Integer discount;


    private HomeCategory homeCategory;
}


