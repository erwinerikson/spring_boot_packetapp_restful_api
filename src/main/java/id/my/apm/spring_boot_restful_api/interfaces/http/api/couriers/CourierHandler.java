package id.my.apm.spring_boot_restful_api.interfaces.http.api.couriers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import id.my.apm.spring_boot_restful_api.application.use_case.CourierUseCase;
import id.my.apm.spring_boot_restful_api.domain.PagingResponse;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CourierResponse;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CreateCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.SearchCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.UpdateCourierRequest;

@Component
public class CourierHandler {
    
    @Autowired
    private CourierUseCase useCase;

    public WebResponse<CourierResponse> create(CreateCourierRequest request) {
        useCase.create(request);

        CourierResponse courierData =
            CourierResponse.builder()
                .initial(request.getInitial())
                .username(request.getUsername())
                .name(request.getName())
                .address(request.getAddress())
                .phone(request.getPhone())
                .courierAreaCode(request.getCourierAreaCode())
                .isActive(1)
                .build();

        return WebResponse.<CourierResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(201)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(courierData)
            .build();
    }

    public WebResponse<CourierResponse> get(@PathVariable("initial") String initial) {
        CourierResponse courierResponse = useCase.get(initial);

        CourierResponse courierData =
            CourierResponse.builder()
                .initial(courierResponse.getInitial())
                .username(courierResponse.getUsername())
                .name(courierResponse.getName())
                .address(courierResponse.getAddress())
                .phone(courierResponse.getPhone())
                .courierAreaCode(courierResponse.getCourierAreaCode())
                .isActive(courierResponse.getIsActive())
                .build();

        return WebResponse.<CourierResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(courierData)
            .build();
    }

    public WebResponse<CourierResponse> update(
        @RequestBody UpdateCourierRequest request,
        @PathVariable("initial") String initial
    ) {
        request.setInitial(initial);
        CourierResponse courierResponse = useCase.update(request);

        CourierResponse courierData =
            CourierResponse.builder()
                .initial(courierResponse.getInitial())
                .username(courierResponse.getUsername())
                .name(courierResponse.getName())
                .address(courierResponse.getAddress())
                .phone(courierResponse.getPhone())
                .courierAreaCode(courierResponse.getCourierAreaCode())
                .isActive(courierResponse.getIsActive())
                .build();

        return WebResponse.<CourierResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(courierData)
            .build();
    }

    public WebResponse<List<CourierResponse>> search(
        @RequestParam(value = "initial", required = false) String initial,
        @RequestParam(value = "name", required = false) String name,
        @RequestParam(value = "address", required = false) String address,
        @RequestParam(value = "phone", required = false) String phone,
        @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
        @RequestParam(value = "size", required = false, defaultValue = "10") Integer size
    ) {
        SearchCourierRequest request = SearchCourierRequest.builder()
            .initial(initial)
            .name(name)
            .address(address)
            .phone(phone)
            .page(page)
            .size(size)
            .build();
        
        Page<Courier> courierPage = useCase.search(request);
        List<CourierResponse> listResponse = courierPage.getContent().stream()
            .map(this::toCourierResponse).toList();
        return WebResponse.<List<CourierResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(listResponse)
            .paging(PagingResponse.builder()
                .currentPage(courierPage.getNumber())
                .totalPage(courierPage.getTotalPages())
                .size(courierPage.getSize())
                .build())
            .build();
    }

    public WebResponse<CourierResponse> delete(@PathVariable("initial") String initial) {
        useCase.delete(initial);

        return WebResponse.<CourierResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(204)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(null)
            .build();
    }

    private CourierResponse toCourierResponse(Courier courier) {
        return CourierResponse.builder()
        .initial(courier.getInitial())
        .username(courier.getUsername())
        .name(courier.getName())
        .address(courier.getAddress())
        .phone(courier.getPhone())
        .courierAreaCode(courier.getCourierAreaCode())
        .isActive(courier.getIsActive())
        .build();
    }
}
