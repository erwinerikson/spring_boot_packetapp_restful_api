package id.my.apm.spring_boot_restful_api.domain.model.packets;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchPacketRequest {
    
    private String id;

    private String pickUpCourier;

    private String deliveryCourier;

    private String sellerId;

    private String packetAreaCode;

    private String pickUpDate;

    private String deliveryDate;

    private String deliveredDate;

    private String transactionDate;

    private String userTransaction;

    private Integer pricePacket;

    private Integer shippingCost;

    private Integer isPaidCash;

    private Integer isReturnPacket;

    private Integer statusPacket;

    @NotNull
    private Integer page;

    @NotNull
    private Integer size;
}
