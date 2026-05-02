package id.my.apm.spring_boot_restful_api.domain.model.packets;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdatePacketRequest {

    @Size(max = 12)
    private String id;
    
    @Size(max = 3)
    private String deliveryCourier;

    @Size(max = 3)
    private String packetAreaCode;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private String deliveryDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private String deliveredDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private String transactionDate;

    @Size(max = 100)
    private String userTransaction;

    private Integer pricePacket;
    
    private Integer shippingCost;

    @Min(0)
    @Max(1)
    private Integer isPaidCash;

    @Min(0)
    @Max(1)
    private Integer isReturnPacket;
    
    @Min(0)
    @Max(5)
    private Integer statusPacket;
}
