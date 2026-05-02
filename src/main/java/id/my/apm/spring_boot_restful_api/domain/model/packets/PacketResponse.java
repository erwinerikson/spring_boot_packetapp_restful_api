package id.my.apm.spring_boot_restful_api.domain.model.packets;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PacketResponse {
    
    private String id;

    private String pickUpCourier;

    private String deliveryCourier;

    private String sellerId;

    private String packetAreaCode;

    private String photoPacketLabel;

    private LocalDateTime pickUpDate;

    private LocalDateTime deliveryDate;

    private LocalDateTime deliveredDate;

    private LocalDateTime transactionDate;

    private String userTransaction;

    private Integer pricePacket;

    private Integer shippingCost;

    private Integer isPaidCash;

    private Integer isReturnPacket;

    private Integer statusPacket;
}
