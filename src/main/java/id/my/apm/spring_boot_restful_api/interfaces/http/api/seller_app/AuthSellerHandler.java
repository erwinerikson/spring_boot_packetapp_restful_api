package id.my.apm.spring_boot_restful_api.interfaces.http.api.seller_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import id.my.apm.spring_boot_restful_api.application.use_case.AuthSellerUseCase;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.LoginSellerAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.TokenSellerResponse;

@Component
public class AuthSellerHandler {
    
    @Autowired
    private AuthSellerUseCase useCase;

    public WebResponse<TokenSellerResponse> login(@RequestBody LoginSellerAppRequest request) {
        TokenSellerResponse tokenResponse = useCase.login(request);

        TokenSellerResponse tokenData =
            TokenSellerResponse.builder()
                .token(tokenResponse.getToken())
                .expiredAt(tokenResponse.getExpiredAt())
                .build();

        return WebResponse.<TokenSellerResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(tokenData)
            .build();
    }

    public WebResponse<String> logout(Seller seller) {
        useCase.logout(seller);

        return WebResponse.<String>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(null)
            .build();
    }
}
