package id.my.apm.spring_boot_restful_api.interfaces.http.api.courier_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import id.my.apm.spring_boot_restful_api.application.use_case.AuthCourierUseCase;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.LoginCourierAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.TokenCourierResponse;

@Component
public class AuthCourierHandler {
    
    @Autowired
    private AuthCourierUseCase useCase;

    public WebResponse<TokenCourierResponse> login(@RequestBody LoginCourierAppRequest request) {
        TokenCourierResponse tokenResponse = useCase.login(request);

        TokenCourierResponse tokenData =
            TokenCourierResponse.builder()
                .token(tokenResponse.getToken())
                .expiredAt(tokenResponse.getExpiredAt())
                .build();

        return WebResponse.<TokenCourierResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(tokenData)
            .build();
    }

    public WebResponse<String> logout(Courier courier) {
        useCase.logout(courier);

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
