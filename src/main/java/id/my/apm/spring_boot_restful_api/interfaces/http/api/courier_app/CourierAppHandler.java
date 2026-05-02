package id.my.apm.spring_boot_restful_api.interfaces.http.api.courier_app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import id.my.apm.spring_boot_restful_api.application.use_case.CourierAppUseCase;
import id.my.apm.spring_boot_restful_api.application.use_case.PacketUseCase;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.UploadCourierAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;
import id.my.apm.spring_boot_restful_api.infrastructure.utils.AppUtils;
import tools.jackson.databind.ObjectMapper;

@Component
public class CourierAppHandler {

    @Autowired
    private CourierAppUseCase courierAppUseCase;

    @Autowired
    private PacketUseCase packetUseCase;
    
    public WebResponse<PacketResponse> upload(
        @RequestParam("file") MultipartFile file,
        @RequestParam("data") String dataJson
    ) {
        ObjectMapper mapper = new ObjectMapper();
        UploadCourierAppRequest data = mapper.readValue(dataJson, UploadCourierAppRequest.class);

        AppUtils.fileTypeValidation(file);

        //AppUtils.checkingFileContents(file);

        PacketResponse uploadResponse = courierAppUseCase.upload(file, data);

        PacketResponse uploadData =
            PacketResponse.builder()
                .id(uploadResponse.getId())
                .pickUpCourier(uploadResponse.getPickUpCourier())
                .sellerId(uploadResponse.getSellerId())
                .photoPacketLabel(uploadResponse.getPhotoPacketLabel())
                .packetAreaCode(uploadResponse.getPacketAreaCode())
                .pricePacket(uploadResponse.getPricePacket())
                .shippingCost(uploadResponse.getShippingCost())
                .isPaidCash(uploadResponse.getIsPaidCash())
                .isReturnPacket(uploadResponse.getIsReturnPacket())
                .build();

        return WebResponse.<PacketResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(uploadData)
            .build();
    }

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

    public WebResponse<List<PacketResponse>> getPickUp(@PathVariable("initial") String initial) {
        List<PacketResponse> packetResponse = courierAppUseCase.getPickUp(initial);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getDelivery(@PathVariable("initial") String initial) {
        List<PacketResponse> packetResponse = courierAppUseCase.getDelivery(initial);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getDelivered(@PathVariable("initial") String initial) {
        List<PacketResponse> packetResponse = courierAppUseCase.getDelivered(initial);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<List<PacketResponse>> getCancelCourier(@PathVariable("initial") String initial) {
        List<PacketResponse> packetResponse = courierAppUseCase.getCancelCourier(initial);

        return WebResponse.<List<PacketResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<PacketResponse> updateDelivery(
        @PathVariable("initial") String initial,
        @PathVariable("id") String id
    ) {
        PacketResponse packetResponse = courierAppUseCase.updateDelivery(initial, id);

        return WebResponse.<PacketResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<PacketResponse> updateDelivered(
        @PathVariable("initial") String initial,
        @PathVariable("id") String id
    ) {
        PacketResponse packetResponse = courierAppUseCase.updateDelivered(initial, id);

        return WebResponse.<PacketResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(packetResponse)
            .build();
    }

    public WebResponse<TransactionResponse> transaction(Courier courier, @PathVariable("initial") String initial) {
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
}
