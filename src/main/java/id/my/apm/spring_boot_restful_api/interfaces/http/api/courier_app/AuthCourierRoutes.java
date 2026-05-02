package id.my.apm.spring_boot_restful_api.interfaces.http.api.courier_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.LoginCourierAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.TokenCourierResponse;

@RestController
public class AuthCourierRoutes {

    @Autowired
    private AuthCourierHandler authCourierHandler;

    @PostMapping(
        path = "/api/auth/courier/login",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TokenCourierResponse> login(@RequestBody LoginCourierAppRequest request) {
        return authCourierHandler.login(request);
    }

    @DeleteMapping(
            path = "/api/auth/courier/logout",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> logout(Courier courier) {
        return authCourierHandler.logout(courier);
    }
}
