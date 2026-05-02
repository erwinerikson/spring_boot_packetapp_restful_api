package id.my.apm.spring_boot_restful_api.interfaces.http.api.seller_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.LoginSellerAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.TokenSellerResponse;

@RestController
public class AuthSellerRoutes {
    
    @Autowired
    private AuthSellerHandler authSellerHandler;

    @PostMapping(
        path = "/api/auth/seller/login",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TokenSellerResponse> login(@RequestBody LoginSellerAppRequest request) {
        return authSellerHandler.login(request);
    }

    @DeleteMapping(
            path = "/api/auth/seller/logout",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> logout(Seller seller) {
        return authSellerHandler.logout(seller);
    }
}
