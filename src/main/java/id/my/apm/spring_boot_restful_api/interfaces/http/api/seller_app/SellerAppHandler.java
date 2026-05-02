package id.my.apm.spring_boot_restful_api.interfaces.http.api.seller_app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

import id.my.apm.spring_boot_restful_api.application.use_case.PacketUseCase;
import id.my.apm.spring_boot_restful_api.application.use_case.SellerAppUseCase;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;

@Component
public class SellerAppHandler {
    
    @Autowired
    private PacketUseCase packetUseCase;

    @Autowired
    private SellerAppUseCase sellerAppUseCase;

    public WebResponse<PacketResponse> getId(@PathVariable("id") String id) {
        PacketResponse packetResponse = packetUseCase.getId(id);

        return WebResponse.<PacketResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getPickUpSeller(@PathVariable("id") String id) {
        List<PacketResponse> packetResponse = sellerAppUseCase.getPickUpSeller(id);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getDeliverySeller(@PathVariable("id") String id) {
        List<PacketResponse> packetResponse = sellerAppUseCase.getDeliverySeller(id);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getDeliveredSeller(@PathVariable("id") String id) {
        List<PacketResponse> packetResponse = sellerAppUseCase.getDeliveredSeller(id);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getCancelSeller(@PathVariable("id") String id) {
        List<PacketResponse> packetResponse = sellerAppUseCase.getCancelSeller(id);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }
}
