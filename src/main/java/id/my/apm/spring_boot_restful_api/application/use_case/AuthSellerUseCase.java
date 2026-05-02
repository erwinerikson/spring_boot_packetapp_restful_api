package id.my.apm.spring_boot_restful_api.application.use_case;

import java.util.Objects;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.LoginSellerAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.TokenSellerResponse;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.SellerRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import id.my.apm.spring_boot_restful_api.infrastructure.utils.AppUtils;

@Service
public class AuthSellerUseCase {
    
    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public TokenSellerResponse login(LoginSellerAppRequest request) {
        validationService.validate(request);

        Seller seller = sellerRepository.findFirstByUsername(request.getUsername());

        if (!Objects.nonNull(seller)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }

        if (BCrypt.checkpw(request.getPassword(), seller.getPassword())) {
            seller.setToken(UUID.randomUUID().toString());
            seller.setTokenExpiredAt(AppUtils.next30Days());
            sellerRepository.save(seller);

            return TokenSellerResponse.builder()
                    .token(seller.getToken())
                    .expiredAt(seller.getTokenExpiredAt())
                    .build();
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }
    }

    @Transactional
    public void logout(Seller seller) {
        seller.setToken(null);
        seller.setTokenExpiredAt(null);

        sellerRepository.save(seller);
    }
}
