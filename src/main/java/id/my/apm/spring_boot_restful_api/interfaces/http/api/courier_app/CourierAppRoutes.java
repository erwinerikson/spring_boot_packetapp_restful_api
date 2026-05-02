package id.my.apm.spring_boot_restful_api.interfaces.http.api.courier_app;

import java.util.List;
import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;

@RestController
public class CourierAppRoutes {

    @Autowired
    private CourierAppHandler courierAppHandler;

    @PostMapping("/api/packets/upload")
        public WebResponse<PacketResponse> upload(
            Courier courier,
            @RequestParam("file") MultipartFile file,
            @RequestParam("data") String dataJson
    ) throws ExecutionException {
        return courierAppHandler.upload(file, dataJson);
    }

    @GetMapping(
            path = "/api/courier/packet/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<PacketResponse> getId(Courier courier, @PathVariable("id") String id) {
        return courierAppHandler.getId(id);
    }

    @GetMapping(
            path = "/api/courier/packet/pick-up/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getPickUp(Courier courier, @PathVariable("initial") String initial) {
        return courierAppHandler.getPickUp(initial);
    }

    @GetMapping(
            path = "/api/courier/packet/delivery/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getDelivery(Courier courier, @PathVariable("initial") String initial) {
        return courierAppHandler.getDelivery(initial);
    }

    @GetMapping(
            path = "/api/courier/packet/delivered/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getDelivered(Courier courier, @PathVariable("initial") String initial) {
        return courierAppHandler.getDelivered(initial);
    }

    @GetMapping(
            path = "/api/courier/packet/cancel/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getCancelCourier(Courier courier, @PathVariable("initial") String initial) {
        return courierAppHandler.getCancelCourier(initial);
    }

    @PutMapping(
            path = "/api/courier/{initial}/packet/delivery/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<PacketResponse> updateDelivery(
        Courier courier,
        @PathVariable("initial") String initial,
        @PathVariable("id") String id
    ) {
        return courierAppHandler.updateDelivery(initial, id);
    }

    @PutMapping(
            path = "/api/courier/{initial}/packet/delivered/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<PacketResponse> updateDelivered(
        Courier courier,
        @PathVariable("initial") String initial,
        @PathVariable("id") String id
    ) {
        return courierAppHandler.updateDelivered(initial, id);
    }

    @GetMapping(
            path = "/api/courier/transaction/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TransactionResponse> transaction(Courier courier, @PathVariable("initial") String initial) {
        return courierAppHandler.transaction(courier, initial);
    }
}
