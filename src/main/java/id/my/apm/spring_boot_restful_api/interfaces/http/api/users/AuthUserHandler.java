package id.my.apm.spring_boot_restful_api.interfaces.http.api.users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import id.my.apm.spring_boot_restful_api.application.use_case.AuthUserUseCase;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.users.LoginUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.TokenUserResponse;

@Component
public class AuthUserHandler {
    
    @Autowired
    private AuthUserUseCase useCase;

    public WebResponse<TokenUserResponse> login(@RequestBody LoginUserRequest request) {
        TokenUserResponse tokenResponse = useCase.login(request);

        TokenUserResponse tokenData = 
            TokenUserResponse.builder()
                .token(tokenResponse.getToken())
                .expiredAt(tokenResponse.getExpiredAt())
                .build();

        return WebResponse.<TokenUserResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(tokenData)
            .build();
    }

    public WebResponse<String> logout(User user) {
        useCase.logout(user);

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
