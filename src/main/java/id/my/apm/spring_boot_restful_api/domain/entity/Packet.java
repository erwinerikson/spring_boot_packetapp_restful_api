package id.my.apm.spring_boot_restful_api.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "packets")
public class Packet {

    @Id
    private String id;

    @Column(name = "delivery_courier")
    private String deliveryCourier;

    @Column(name = "seller_id")
    private String sellerId;

    @Column(name = "packet_area_code")
    private String packetAreaCode;

    @Column(name = "photo_packet_label")
    private String photoPacketLabel;

    @Column(name = "pick_up_date")
    private LocalDateTime pickUpDate;

    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;

    @Column(name = "delivered_date")
    private LocalDateTime deliveredDate;

    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;

    @Column(name = "user_transaction")
    private String userTransaction;

    @Column(name = "price_packet")
    private Integer pricePacket;

    @Column(name = "shipping_cost")
    private Integer shippingCost;

    @Column(name = "is_paid_cash")
    private Integer isPaidCash;

    @Column(name = "is_return_packet")
    private Integer isReturnPacket;

    @Column(name = "status_packet")
    private Integer statusPacket;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "pickUpCourier", referencedColumnName = "initial")
    private Courier courier;

    public void setPickUpDate(LocalDateTime pickUpDate) {
        this.pickUpDate = pickUpDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setDeliveredDate(LocalDateTime deliveredDate) {
        this.deliveredDate = deliveredDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
