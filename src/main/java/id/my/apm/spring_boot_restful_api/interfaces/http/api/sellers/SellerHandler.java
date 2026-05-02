package id.my.apm.spring_boot_restful_api.interfaces.http.api.sellers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import id.my.apm.spring_boot_restful_api.application.use_case.SellerUseCase;
import id.my.apm.spring_boot_restful_api.domain.PagingResponse;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.CreateSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.SearchSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.SellerResponse;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.UpdateSellerRequest;

@Component
public class SellerHandler {
    
    @Autowired
    private SellerUseCase useCase;

    public WebResponse<SellerResponse> create(CreateSellerRequest request) {
        useCase.create(request);

        SellerResponse sellerData =
            SellerResponse.builder()
                .initCourier(request.getInitCourier())
                .name(request.getName())
                .address(request.getAddress())
                .phone(request.getPhone())
                .bankName(request.getBankName())
                .bankAccount(request.getBankAccount())
                .accountHolderName(request.getAccountHolderName())
                .sellerAreaCode(request.getSellerAreaCode())
                .isActive(1)
                .build();

        return WebResponse.<SellerResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(201)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(sellerData)
            .build();

    }

    public WebResponse<SellerResponse> get(@PathVariable("id") String id) {
        SellerResponse sellerResponse = useCase.get(id);

        SellerResponse sellerData =
            SellerResponse.builder()
                .initCourier(sellerResponse.getInitCourier())
                .name(sellerResponse.getName())
                .address(sellerResponse.getAddress())
                .phone(sellerResponse.getPhone())
                .bankName(sellerResponse.getBankName())
                .bankAccount(sellerResponse.getBankAccount())
                .accountHolderName(sellerResponse.getAccountHolderName())
                .sellerAreaCode(sellerResponse.getSellerAreaCode())
                .isActive(sellerResponse.getIsActive())
                .build();

        return WebResponse.<SellerResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(sellerData)
            .build();
    }

    public WebResponse<SellerResponse> update(
        @RequestBody UpdateSellerRequest request,
        @PathVariable("id") String id
    ) {
        request.setId(id);
        SellerResponse sellerResponse = useCase.update(request, id);

        SellerResponse sellerData =
            SellerResponse.builder()
                .initCourier(sellerResponse.getInitCourier())
                .name(sellerResponse.getName())
                .address(sellerResponse.getAddress())
                .phone(sellerResponse.getPhone())
                .bankName(sellerResponse.getBankName())
                .bankAccount(sellerResponse.getBankAccount())
                .accountHolderName(sellerResponse.getAccountHolderName())
                .sellerAreaCode(sellerResponse.getSellerAreaCode())
                .isActive(sellerResponse.getIsActive())
                .build();

        return WebResponse.<SellerResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(sellerData)
            .build();
    }

    public WebResponse<List<SellerResponse>> search(
        @RequestParam(value = "initCourier", required = false) String initCourier,
        @RequestParam(value = "name", required = false) String name,
        @RequestParam(value = "address", required = false) String address,
        @RequestParam(value = "phone", required = false) String phone,
        @RequestParam(value = "sellerAreaCode", required = false) String sellerAreaCode,
        @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
        @RequestParam(value = "size", required = false, defaultValue = "10") Integer size
    ) {
        SearchSellerRequest request = SearchSellerRequest.builder()
            .initCourier(initCourier)
            .name(name)
            .address(address)
            .phone(phone)
            .sellerAreaCode(sellerAreaCode)
            .page(page)
            .size(size)
            .build();

        Page<Seller> sellerPage = useCase.search(request);
        List<SellerResponse> listResponse = sellerPage.getContent().stream()
            .map(this::toSellerResponse).toList();
        return WebResponse.<List<SellerResponse>>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(listResponse)
            .paging(PagingResponse.builder()
                .currentPage(sellerPage.getNumber())
                .totalPage(sellerPage.getTotalPages())
                .size(sellerPage.getSize())
                .build())
            .build();
    }

    public WebResponse<SellerResponse> delete(@PathVariable("id") String id) {
        useCase.delete(id);

        return WebResponse.<SellerResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(204)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(null)
            .build();
    }

    private SellerResponse toSellerResponse(Seller seller) {
        return SellerResponse.builder()
            .initCourier(seller.getInitCourier())
            .name(seller.getName())
            .address(seller.getAddress())
            .phone(seller.getPhone())
            .bankName(seller.getBankName())
            .bankAccount(seller.getBankAccount())
            .accountHolderName(seller.getAccountHolderName())
            .sellerAreaCode(seller.getSellerAreaCode())
            .isActive(seller.getIsActive())
            .build();
    }
}
