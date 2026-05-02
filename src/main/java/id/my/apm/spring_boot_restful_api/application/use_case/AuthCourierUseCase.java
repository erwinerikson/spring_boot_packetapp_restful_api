package id.my.apm.spring_boot_restful_api.application.use_case;

import java.util.Objects;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.LoginCourierAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.TokenCourierResponse;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import id.my.apm.spring_boot_restful_api.infrastructure.utils.AppUtils;

@Service
public class AuthCourierUseCase {
    
    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public TokenCourierResponse login(LoginCourierAppRequest request) {
        validationService.validate(request);

        Courier courier = courierRepository.findFirstByUsername(request.getUsername());

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }

        if (BCrypt.checkpw(request.getPassword(), courier.getPassword())) {
            courier.setToken(UUID.randomUUID().toString());
            courier.setTokenExpiredAt(AppUtils.next30Days());
            courierRepository.save(courier);

            return TokenCourierResponse.builder()
                    .token(courier.getToken())
                    .expiredAt(courier.getTokenExpiredAt())
                    .build();
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }
    }

    @Transactional
    public void logout(Courier courier) {
        courier.setToken(null);
        courier.setTokenExpiredAt(null);

        courierRepository.save(courier);
    }
}
