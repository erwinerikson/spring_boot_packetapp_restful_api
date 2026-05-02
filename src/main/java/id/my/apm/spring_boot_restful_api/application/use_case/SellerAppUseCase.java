package id.my.apm.spring_boot_restful_api.application.use_case;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.SellerRepository;

@Service
public class SellerAppUseCase {

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private PacketRepository packetRepository;

    @Transactional(readOnly = true)
    public List<PacketResponse> getPickUpSeller(String sellerId) {

        sellerRepository.findById(sellerId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not Found"));

        List<Packet> packets = packetRepository.findAllBySellerIdAndStatusPacket(sellerId, 0);

        return packets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getDeliverySeller(String sellerId) {

        sellerRepository.findById(sellerId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not Found"));
        
        List<Packet> packets = packetRepository.findAllBySellerIdAndStatusPacket(sellerId, 1);

        return packets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getDeliveredSeller(String sellerId) {

        sellerRepository.findById(sellerId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not Found"));

        List<Packet> allPackets = new ArrayList<>();

        allPackets.addAll(packetRepository.findAllBySellerIdAndStatusPacket(sellerId, 2));
        allPackets.addAll(packetRepository.findAllBySellerIdAndStatusPacket(sellerId, 3));

        return allPackets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getCancelSeller(String sellerId) {

        sellerRepository.findById(sellerId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not Found"));
        
        List<Packet> packets = packetRepository.findAllBySellerIdAndStatusPacket(sellerId, 4);

        return packets.stream().map(this::toPacketResponse).toList();
    }

    private PacketResponse toPacketResponse(Packet packet) {
        return PacketResponse.builder()
            .id(packet.getId())
            .pickUpCourier(packet.getCourier().getInitial())
            .deliveryCourier(packet.getDeliveryCourier())
            .sellerId(packet.getSellerId())
            .packetAreaCode(packet.getPacketAreaCode())
            .photoPacketLabel(packet.getPhotoPacketLabel())
            .pickUpDate(packet.getPickUpDate())
            .deliveryDate(packet.getDeliveryDate())
            .deliveredDate(packet.getDeliveredDate())
            .pricePacket(packet.getPricePacket())
            .shippingCost(packet.getShippingCost())
            .isPaidCash(packet.getIsPaidCash())
            .isReturnPacket(packet.getIsReturnPacket())
            .statusPacket(packet.getStatusPacket())
            .build();
    }
}
