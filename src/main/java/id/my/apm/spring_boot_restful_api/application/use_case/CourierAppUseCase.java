package id.my.apm.spring_boot_restful_api.application.use_case;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.UploadCourierAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.utils.AppUtils;

@Service
public class CourierAppUseCase {
    
    @Autowired
    private PacketRepository packetRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public PacketResponse upload(MultipartFile file, UploadCourierAppRequest request) {
        validationService.validate(request);

        Courier courier = courierRepository.findByInitial(request.getPickUpCourier())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier not Found"));

        if (!areaRepository.existsById(request.getPacketAreaCode())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Area not Found");
        }

        String linkPhoto = AppUtils.saveImage(file);

        String maxId = AppUtils.getNextId(packetRepository.findMaxIdWithPrefix());

        Packet packet = new Packet();
        packet.setId(maxId);
        packet.setCourier(courier);
        packet.setSellerId(request.getSellerId());
        packet.setPacketAreaCode(request.getPacketAreaCode());
        packet.setPhotoPacketLabel(linkPhoto);
        packet.setPickUpDate(LocalDateTime.now());
        packet.setPricePacket(request.getPricePacket());
        packet.setShippingCost(request.getShippingCost());
        packet.setIsPaidCash(request.getIsPaidCash());
        packet.setIsReturnPacket(request.getIsReturnPacket());
        packet.setStatusPacket(0);
        packetRepository.save(packet);

        return toPacketResponse(packet);
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getPickUp(String initial) {

        Courier courier = courierRepository.findFirstByInitial(initial);

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        List<Packet> packets = packetRepository.findAllByCourierAndStatusPacket(courier, 0);

        return packets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getDelivery(String initial) {

        Courier courier = courierRepository.findFirstByInitial(initial);

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        List<Packet> packets = packetRepository.findAllByDeliveryCourierAndStatusPacket(initial, 1);

        return packets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getDelivered(String initial) {

        Courier courier = courierRepository.findFirstByInitial(initial);

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        List<Packet> allPackets = new ArrayList<>();

        allPackets.addAll(packetRepository.findAllByDeliveryCourierAndStatusPacket(initial, 2));
        allPackets.addAll(packetRepository.findAllByDeliveryCourierAndStatusPacket(initial, 3));

        return allPackets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PacketResponse> getCancelCourier(String initial) {

        Courier courier = courierRepository.findFirstByInitial(initial);

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        List<Packet> packets = packetRepository.findAllByCourierAndStatusPacket(courier, 4);

        return packets.stream().map(this::toPacketResponse).toList();
    }

    @Transactional
    public PacketResponse updateDelivery(String initial, String id) {

        courierRepository.findByInitial(initial)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unregistered courier"));

        Packet packet = packetRepository.findFirstById(id);

        if (!Objects.nonNull(packet)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Packet not found");
        }
        
        if (packet.getStatusPacket() != 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Your request is incorrect");
        }

        packet.setDeliveryCourier(initial);
        packet.setDeliveryDate(LocalDateTime.now());
        packet.setStatusPacket(1);
        packet.setUpdatedAt(LocalDateTime.now());
        packetRepository.save(packet);

        return toPacketResponse(packet);
    }

    @Transactional
    public PacketResponse updateDelivered(String initial, String id) {

        courierRepository.findByInitial(initial)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unregistered courier"));

        Packet packet = packetRepository.findFirstById(id);

        if (!Objects.nonNull(packet)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Packet not found");
        }

        if (packet.getStatusPacket() != 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Your request is incorrect");
        }

        packet.setDeliveredDate(LocalDateTime.now());
        packet.setStatusPacket(2);
        packet.setUpdatedAt(LocalDateTime.now());
        packetRepository.save(packet);

        return toPacketResponse(packet);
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
