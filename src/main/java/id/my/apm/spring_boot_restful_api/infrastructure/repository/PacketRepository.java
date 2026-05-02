package id.my.apm.spring_boot_restful_api.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;

public interface PacketRepository extends JpaRepository<Packet, String>, JpaSpecificationExecutor<Packet> {
    
    Packet findFirstById(String id);

    Packet findByCourier(Courier courier);

    @Query("SELECT MAX(u.id) FROM Packet u WHERE u.id LIKE 'PK%'")
    String findMaxIdWithPrefix();

    List<Packet> findAllByCourierAndStatusPacket(Courier courier, Integer statusPaket);

    List<Packet> findAllByDeliveryCourierAndStatusPacket(String initial, Integer statusPaket);

    List<Packet> findAllBySellerIdAndStatusPacket(String sellerId, Integer statusPaket);

    List<Packet> findAllByStatusPacket(Integer statusPaket);

    @Query("SELECT SUM(p.pricePacket) FROM Packet p WHERE p.deliveryCourier = :courier AND p.statusPacket = :status")
    Integer sumPriceByCourierAndStatus(@Param("courier") String courier, @Param("status") Integer status);

    @Query("SELECT SUM(p.pricePacket) FROM Packet p WHERE p.deliveryCourier = :courier AND p.isPaidCash = :paidcash AND p.statusPacket = :status")
    Integer sumPriceByCourierAndPaidCashAndStatus(@Param("courier") String courier, @Param("paidcash") Integer paidcash, @Param("status") Integer status);

    @Query("SELECT SUM(p.shippingCost) FROM Packet p WHERE p.deliveryCourier = :courier AND p.statusPacket = :status")
    Integer sumShippingCostByCourierAndStatus(@Param("courier") String courier, @Param("status") Integer status);
}
