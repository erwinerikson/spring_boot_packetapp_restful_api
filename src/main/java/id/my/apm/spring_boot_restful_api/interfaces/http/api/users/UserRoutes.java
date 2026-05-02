package id.my.apm.spring_boot_restful_api.interfaces.http.api.users;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.UpdatePacketRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.RegisterUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.UpdateUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.UserResponse;

@RestController
public class UserRoutes {
    
    @Autowired
    private UserHandler userHandler;

    @PostMapping(
        path = "/api/users",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<UserResponse> register(@RequestBody RegisterUserRequest request) {
        return userHandler.register(request);
    }

    @GetMapping(
            path = "/api/users/current",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<UserResponse> get(User user) {
        return userHandler.get(user);
    }

    @PatchMapping(
            path = "/api/users/current",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<UserResponse> update(User user, @RequestBody UpdateUserRequest request) {
        return userHandler.update(user, request);
    }

    @PatchMapping(
            path = "/api/users/packets",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<PacketResponse> updatePacket(User user, @RequestBody UpdatePacketRequest request) {
        return userHandler.updatePacket(user, request);
    }

    @GetMapping(
            path = "/api/users/packets/search",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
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
        return userHandler.search(user, id, pickUpCourier, deliveryCourier, sellerId, packetAreaCode,
            pickUpDate, deliveryDate, deliveredDate, transactionDate, userTransaction, pricePacket,
            shippingCost, isPaidCash, isReturnPacket, statusPacket, page, size);
    }

    @GetMapping(
            path = "/api/users/transaction/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TransactionResponse> transaction(User user, @PathVariable("initial") String initial) {
        return userHandler.transaction(user, initial);
    }

    @DeleteMapping(
            path = "/api/users/packets/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> delete(User user, @PathVariable("id") String id) {
        return userHandler.delete(user, id);
    }
}
