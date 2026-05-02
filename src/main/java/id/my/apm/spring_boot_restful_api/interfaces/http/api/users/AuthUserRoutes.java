package id.my.apm.spring_boot_restful_api.interfaces.http.api.users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.users.LoginUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.TokenUserResponse;

@RestController
public class AuthUserRoutes {
    
    @Autowired
    private AuthUserHandler authUserHandler;

    @PostMapping(
        path = "/api/auth/login",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TokenUserResponse> login(@RequestBody LoginUserRequest request) {
        return authUserHandler.login(request);
    }

    @DeleteMapping(
            path = "/api/auth/logout",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> logout(User user) {
        return authUserHandler.logout(user);
    }
}
