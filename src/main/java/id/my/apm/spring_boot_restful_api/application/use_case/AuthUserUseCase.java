package id.my.apm.spring_boot_restful_api.application.use_case;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.users.LoginUserRequest;
import id.my.apm.spring_boot_restful_api.domain.model.users.TokenUserResponse;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import id.my.apm.spring_boot_restful_api.infrastructure.utils.AppUtils;

@Service
public class AuthUserUseCase {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public TokenUserResponse login(LoginUserRequest request) {
        validationService.validate(request);

        User user = userRepository.findById(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong"));

        if (BCrypt.checkpw(request.getPassword(), user.getPassword())) {
            user.setToken(UUID.randomUUID().toString());
            user.setTokenExpiredAt(AppUtils.next30Days());
            userRepository.save(user);

            return TokenUserResponse.builder()
                    .token(user.getToken())
                    .expiredAt(user.getTokenExpiredAt())
                    .build();
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }
    }

    @Transactional
    public void logout(User user) {
        user.setToken(null);
        user.setTokenExpiredAt(null);

        userRepository.save(user);
    }
}
