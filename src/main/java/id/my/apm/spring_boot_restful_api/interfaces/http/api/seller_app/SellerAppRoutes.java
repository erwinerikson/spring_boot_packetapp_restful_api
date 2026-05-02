package id.my.apm.spring_boot_restful_api.interfaces.http.api.seller_app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;

@RestController
public class SellerAppRoutes {
    
    @Autowired
    private SellerAppHandler sellerAppHandler;

    @GetMapping(
            path = "/api/seller/packet/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<PacketResponse> getId(Seller seller, @PathVariable("id") String id) {
        return sellerAppHandler.getId(id);
    }

    @GetMapping(
            path = "/api/seller/packet/pick-up/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getPickUpSeller(Seller seller, @PathVariable("id") String id) {
        return sellerAppHandler.getPickUpSeller(id);
    }

    @GetMapping(
            path = "/api/seller/packet/delivery/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getDeliverySeller(Seller seller, @PathVariable("id") String id) {
        return sellerAppHandler.getDeliverySeller(id);
    }

    @GetMapping(
            path = "/api/seller/packet/delivered/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getDeliveredSeller(Seller seller, @PathVariable("id") String id) {
        return sellerAppHandler.getDeliveredSeller(id);
    }

    @GetMapping(
            path = "/api/seller/packet/cancel/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<PacketResponse>> getCancelSeller(Seller seller, @PathVariable("id") String id) {
        return sellerAppHandler.getCancelSeller(id);
    }
}
