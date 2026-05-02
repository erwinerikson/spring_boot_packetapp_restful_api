package id.my.apm.spring_boot_restful_api.domain.model.courier_app;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UploadCourierAppRequest {
    
    @NotBlank
    @Size(max = 3)
    private String pickUpCourier;

    @Size(max = 100)
    private String sellerId;

    @Size(max = 3)
    private String packetAreaCode;

    private Integer pricePacket;

    private Integer shippingCost;

    private Integer isPaidCash;

    private Integer isReturnPacket;
}
