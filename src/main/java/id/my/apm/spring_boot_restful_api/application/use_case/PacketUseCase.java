package id.my.apm.spring_boot_restful_api.application.use_case;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.SearchPacketRequest;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.UpdatePacketRequest;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.utils.AppUtils;
import jakarta.persistence.criteria.Predicate;

@Service
public class PacketUseCase {

    @Autowired
    private PacketRepository packetRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional(readOnly = true)
    public PacketResponse getId(String id) {

        Packet packet = packetRepository.findFirstById(id);

        if (!Objects.nonNull(packet)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Packet not found");
        }

        return toPacketResponse(packet);
    }

    @Transactional
    public PacketResponse updatePacket(UpdatePacketRequest request) {
        validationService.validate(request);

        Packet packet = packetRepository.findFirstById(request.getId());

        if (!Objects.nonNull(packet)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Packet not found");
        }

        if (Objects.nonNull(request.getDeliveryCourier())) {
            if (!courierRepository.existsById(request.getDeliveryCourier())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unregistered courier");
            }
            packet.setDeliveryCourier(request.getDeliveryCourier());
        }

        if (Objects.nonNull(request.getPacketAreaCode())) {
            if (!areaRepository.existsById(request.getPacketAreaCode())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unregistered area");
            }
            packet.setPacketAreaCode(request.getPacketAreaCode());
        }

        if (Objects.nonNull(request.getDeliveryDate())) {
            packet.setDeliveryDate(AppUtils.dateFormatter(request.getDeliveryDate()));
        }

        if (Objects.nonNull(request.getDeliveredDate())) {
            packet.setDeliveredDate(AppUtils.dateFormatter(request.getDeliveredDate()));
        }

        if (Objects.nonNull(request.getTransactionDate())) {
            packet.setTransactionDate(AppUtils.dateFormatter(request.getTransactionDate()));
        }

        if (Objects.nonNull(request.getUserTransaction())) {
            if (!userRepository.existsById(request.getUserTransaction())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unregistered user");
            }
            packet.setUserTransaction(request.getUserTransaction());
        }

        if (Objects.nonNull(request.getPricePacket())) {
            packet.setPricePacket(request.getPricePacket());
        }

        if (Objects.nonNull(request.getShippingCost())) {
            packet.setShippingCost(request.getShippingCost());
        }

        if (Objects.nonNull(request.getIsPaidCash())) {
            packet.setIsPaidCash(request.getIsPaidCash());
        }

        if (Objects.nonNull(request.getIsReturnPacket())) {
            packet.setIsReturnPacket(request.getIsReturnPacket());
        }

        if (Objects.nonNull(request.getStatusPacket())) {
            packet.setStatusPacket(request.getStatusPacket());
        }

        packet.setUpdatedAt(LocalDateTime.now());
        packetRepository.save(packet);

        return toPacketResponse(packet);
    }

    @Transactional(readOnly = true)
    public Page<Packet> search(SearchPacketRequest request) {
        Specification<Packet> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (Objects.nonNull(request.getId())) {
                predicates.add(builder.like(root.get("id"), "%" + request.getId() + "%"));
            }
            if (Objects.nonNull(request.getPickUpCourier())) {
                if (request.getPickUpCourier() != "") {
                    Courier courier = courierRepository.findFirstByInitial(request.getPickUpCourier());
                    predicates.add(builder.equal(root.get("courier"), courier));
                }
            }
            if (Objects.nonNull(request.getDeliveryCourier())) {
                predicates.add(builder.like(root.get("deliveryCourier"), "%" + request.getDeliveryCourier() + "%"));
            }
            if (Objects.nonNull(request.getSellerId())) {
                predicates.add(builder.like(root.get("sellerId"), "%" + request.getSellerId() + "%"));
            }
            if (Objects.nonNull(request.getPacketAreaCode())) {
                predicates.add(builder.like(root.get("packetAreaCode"), "%" + request.getPacketAreaCode() + "%"));
            }
            if (Objects.nonNull(request.getPickUpDate())) {
                if (request.getPickUpDate() != "") {
                    predicates.add(builder.between(root.get("pickUpDate"), AppUtils.dateStart(request.getPickUpDate()), AppUtils.dateEnd(request.getPickUpDate())));
                }
            }
            if (Objects.nonNull(request.getDeliveryDate())) {
                if (request.getDeliveryDate() != "") {
                    predicates.add(builder.between(root.get("deliveryDate"), AppUtils.dateStart(request.getDeliveryDate()), AppUtils.dateEnd(request.getDeliveryDate())));
                }
            }
            if (Objects.nonNull(request.getDeliveredDate())) {
                if (request.getDeliveredDate() != "") {
                    predicates.add(builder.between(root.get("deliveredDate"), AppUtils.dateStart(request.getDeliveredDate()), AppUtils.dateEnd(request.getDeliveredDate())));
                }
            }
            if (Objects.nonNull(request.getTransactionDate())) {
                if (request.getTransactionDate() != "") {
                    predicates.add(builder.between(root.get("transactionDate"), AppUtils.dateStart(request.getTransactionDate()), AppUtils.dateEnd(request.getTransactionDate())));
                }
            }
            if (Objects.nonNull(request.getUserTransaction())) {
                predicates.add(builder.like(root.get("userTransaction"), "%" + request.getUserTransaction() + "%"));
            }
            if (Objects.nonNull(request.getPricePacket())) {
                predicates.add(builder.equal(root.get("pricePacket"), request.getPricePacket()));
            }
            if (Objects.nonNull(request.getShippingCost())) {
                predicates.add(builder.equal(root.get("shippingCost"), request.getShippingCost()));
            }
            if (Objects.nonNull(request.getIsPaidCash())) {
                predicates.add(builder.equal(root.get("isPaidCash"), request.getIsPaidCash()));
            }
            if (Objects.nonNull(request.getIsReturnPacket())) {
                predicates.add(builder.equal(root.get("isReturnPacket"), request.getIsReturnPacket()));
            }
            if (Objects.nonNull(request.getStatusPacket())) {
                predicates.add(builder.equal(root.get("statusPacket"), request.getStatusPacket()));
            }

            return query.where(predicates.toArray(new Predicate[]{})).getRestriction(); 
        };
        Pageable pageable = PageRequest.of(
            request.getPage() != null ? request.getPage() : 0,
            request.getSize() != null ? request.getSize() : 10
        );
        Page<Packet> packets = packetRepository.findAll(specification, pageable);

        return packets;
    }

    @Transactional
    public TransactionResponse transaction(String initial) {

        if (!courierRepository.existsById(initial)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        Integer totalDeliveryPrice = packetRepository.sumPriceByCourierAndStatus(initial, 2);
        if (totalDeliveryPrice == null) {
            totalDeliveryPrice = 0;
        }

        Integer totalPricePaidInCash = packetRepository.sumPriceByCourierAndPaidCashAndStatus(initial, 1, 0);
        if (totalPricePaidInCash == null) {
            totalPricePaidInCash = 0;
        }

        Integer totalShippingCost = packetRepository.sumShippingCostByCourierAndStatus(initial, 2);
        if (totalShippingCost == null) {
            totalShippingCost = 0;
        }

        List<Integer> totals = AppUtils.transactions(totalDeliveryPrice, totalPricePaidInCash, totalShippingCost);
        TransactionResponse transResponse = new TransactionResponse();
        transResponse.setTotalDeliveryPrice(totals.get(0));
        transResponse.setTotalPricePaidInCash(totals.get(1));
        transResponse.setRemainingDeliveryMoney(totals.get(2));
        transResponse.setTotalShippingCost(totals.get(3));
        transResponse.setTotalFeeShippingCost(totals.get(4));
        transResponse.setTotalTransactions(totals.get(5));

        return transResponse;
    }

    @Transactional
    public void delete(String id) {

        Packet packet = packetRepository.findFirstById(id);

        if (!Objects.nonNull(packet)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Packet not found");
        }

        packetRepository.delete(packet);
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
            .transactionDate(packet.getTransactionDate())
            .userTransaction(packet.getUserTransaction())
            .pricePacket(packet.getPricePacket())
            .shippingCost(packet.getShippingCost())
            .isPaidCash(packet.getIsPaidCash())
            .isReturnPacket(packet.getIsReturnPacket())
            .statusPacket(packet.getStatusPacket())
            .build();
    }
}
