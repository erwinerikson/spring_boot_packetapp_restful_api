package id.my.apm.spring_boot_restful_api.interfaces.http.api.users;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import id.my.apm.spring_boot_restful_api.application.use_case.PacketUseCase;
import id.my.apm.spring_boot_restful_api.application.use_case.UserUseCase;
import id.my.apm.spring_boot_restful_api.domain.PagingResponse;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.SearchPacketRequest;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.UpdatePacketRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.RegisterUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.UpdateUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.UserResponse;

@Component
public class UserHandler {

    @Autowired
    private UserUseCase useCase;

    @Autowired
    private PacketUseCase packetUseCase;

    public WebResponse<UserResponse> register(RegisterUserRequest request) {
        useCase.register(request);

        UserResponse userData = 
            UserResponse.builder()
                .username(request.getUsername())
                .name(request.getName())
                .build();

        return WebResponse.<UserResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(201)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(userData)
            .build();
    }

    public WebResponse<UserResponse> get(User user) {
        UserResponse userResponse = useCase.get(user);

        UserResponse userData = 
            UserResponse.builder()
                .username(userResponse.getUsername())
                .name(userResponse.getName())
                .build();

        return WebResponse.<UserResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(userData)
            .build();
    }

    public WebResponse<UserResponse> update(User user, @RequestBody UpdateUserRequest request) {
        UserResponse userResponse = useCase.update(user, request);

        UserResponse userData = 
            UserResponse.builder()
                .username(userResponse.getUsername())
                .name(userResponse.getName())
                .build();

        return WebResponse.<UserResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(userData)
            .build();
    }

    public WebResponse<PacketResponse> updatePacket(User user, @RequestBody UpdatePacketRequest request) {
        PacketResponse packetResponse = packetUseCase.updatePacket(request);

        return WebResponse.<PacketResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> search(
        User user,
        @RequestParam(value = "id", required = false) String id,
        @RequestParam(value = "pickUpCourier", required = false) String pickUpCourier,
        @RequestParam(value = "deliveryCourier", required = false) String deliveryCourier,
        @RequestParam(value = "sellerId", required = false) String sellerId,
        @RequestParam(value = "packetAreaCode", required = false) String packetAreaCode,
        @RequestParam(value = "pickUpDate", required = false) String pickUpDate,
        @RequestParam(value = "deliveryDate", required = false) String deliveryDate,
        @RequestParam(value = "deliveredDate", required = false) String deliveredDate,
        @RequestParam(value = "transactionDate", required = false) String transactionDate,
        @RequestParam(value = "userTransaction", required = false) String userTransaction,
        @RequestParam(value = "pricePacket", required = false) Integer pricePacket,
        @RequestParam(value = "shippingCost", required = false) Integer shippingCost,
        @RequestParam(value = "isPaidCash", required = false) Integer isPaidCash,
        @RequestParam(value = "isReturnPacket", required = false) Integer isReturnPacket,
        @RequestParam(value = "statusPacket", required = false) Integer statusPacket,
        @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
        @RequestParam(value = "size", required = false, defaultValue = "10") Integer size
    ) {
        SearchPacketRequest request = SearchPacketRequest.builder()
            .id(id)
            .pickUpCourier(pickUpCourier)
            .deliveryCourier(deliveryCourier)
            .sellerId(sellerId)
            .packetAreaCode(packetAreaCode)
            .pickUpDate(pickUpDate)
            .deliveryDate(deliveryDate)
            .deliveredDate(deliveredDate)
            .transactionDate(transactionDate)
            .userTransaction(userTransaction)
            .pricePacket(pricePacket)
            .shippingCost(shippingCost)
            .isPaidCash(isPaidCash)
            .isReturnPacket(isReturnPacket)
            .statusPacket(statusPacket)
            .page(page)
            .size(size)
            .build();

        Page<Packet> packetPage = packetUseCase.search(request);
        List<PacketResponse> listResponse = packetPage.getContent().stream()
            .map(this::toPacketResponse).toList();
        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(listResponse)
            .paging(PagingResponse.builder()
                .currentPage(packetPage.getNumber())
                .totalPage(packetPage.getTotalPages())
                .size(packetPage.getSize())
                .build())
            .build();
    }

    public WebResponse<TransactionResponse> transaction(User user, @PathVariable("initial") String initial) {
        TransactionResponse transactionResponse = packetUseCase.transaction(initial);

        return WebResponse.<TransactionResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(transactionResponse)
            .build();
    }

    public WebResponse<String> delete(User user, @PathVariable("id") String id) {
        packetUseCase.delete(id);

        return WebResponse.<String>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(204)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(null)
            .build();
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
