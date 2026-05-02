package id.my.apm.spring_boot_restful_api.application.use_case;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.CreateSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.SearchSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.SellerResponse;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.UpdateSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.SellerRepository;
import jakarta.persistence.criteria.Predicate;

@Service
public class SellerUseCase {
    
    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public void create(CreateSellerRequest request) {
        validationService.validate(request);

        if (Objects.nonNull(sellerRepository.findFirstByUsername(request.getUsername()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier username already created");
        }

        Seller seller = new Seller();
        seller.setId(UUID.randomUUID().toString());
        seller.setInitCourier(request.getInitCourier());
        seller.setUsername(request.getUsername());
        seller.setPassword(request.getPassword());
        seller.setName(request.getName());
        seller.setAddress(request.getAddress());
        seller.setPhone(request.getPhone());
        seller.setBankName(request.getBankName());
        seller.setBankAccount(request.getBankAccount());
        seller.setAccountHolderName(request.getAccountHolderName());
        seller.setSellerAreaCode(request.getSellerAreaCode());
        seller.setRegisteredDate(LocalDateTime.now());
        seller.setIsActive(1);
        sellerRepository.save(seller);
    }

    @Transactional(readOnly = true)
    public SellerResponse get(String id) {

        Seller seller = sellerRepository.findFirstById(id);

        if (!Objects.nonNull(seller)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not found");
        }

        return toSellerResponse(seller);
    }

    @Transactional
    public SellerResponse update(UpdateSellerRequest request, String id) {
        validationService.validate(request);

        Seller seller = sellerRepository.findFirstById(id);

        if (!Objects.nonNull(seller)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not found");
        }

        if (!Objects.nonNull(seller)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        if (Objects.nonNull(request.getInitCourier())) {
            if (!courierRepository.existsById(request.getInitCourier())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier Initial not found");
            }
            seller.setInitCourier(request.getInitCourier());
        }

        if (Objects.nonNull(request.getPassword())) {
            seller.setPassword(request.getPassword());
        }

        if (Objects.nonNull(request.getName())) {
            seller.setName(request.getName());
        }

        if (Objects.nonNull(request.getAddress())) {
            seller.setAddress(request.getAddress());
        }

        if (Objects.nonNull(request.getPhone())) {
            seller.setPhone(request.getPhone());
        }

        if (Objects.nonNull(request.getBankName())) {
            seller.setBankName(request.getBankName());
        }

        if (Objects.nonNull(request.getBankAccount())) {
            seller.setBankAccount(request.getBankAccount());
        }

        if (Objects.nonNull(request.getAccountHolderName())) {
            seller.setAccountHolderName(request.getAccountHolderName());
        }

        if (Objects.nonNull(request.getSellerAreaCode())) {
            if (!areaRepository.existsById(request.getSellerAreaCode())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Area not found");
            }
            seller.setSellerAreaCode(request.getSellerAreaCode());
        }

        if (Objects.nonNull(request.getIsActive())) {
            seller.setIsActive(request.getIsActive());
        }

        seller.setUpdatedAt(LocalDateTime.now());
        sellerRepository.save(seller);

        return toSellerResponse(seller);
    }

    @Transactional
    public void delete(String id) {

        Seller seller = sellerRepository.findFirstById(id);

        if (!Objects.nonNull(seller)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seller not found");
        }

        sellerRepository.delete(seller);
    }

    @Transactional(readOnly = true)
    public Page<Seller> search(SearchSellerRequest request) {
        Specification<Seller> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (Objects.nonNull(request.getInitCourier())) {
                predicates.add(builder.like(root.get("initCourier"), "%" + request.getInitCourier() + "%"));
            }
            if (Objects.nonNull(request.getName())) {
                predicates.add(builder.like(root.get("name"), "%" + request.getName() + "%"));
            }
            if (Objects.nonNull(request.getAddress())) {
                predicates.add(builder.like(root.get("address"), "%" + request.getAddress() + "%"));
            }
            if (Objects.nonNull(request.getPhone())) {
                predicates.add(builder.like(root.get("phone"), "%" + request.getPhone() + "%"));
            }
            if (Objects.nonNull(request.getSellerAreaCode())) {
                predicates.add(builder.like(root.get("sellerAreaCode"), "%" + request.getSellerAreaCode() + "%"));
            }

            return query.where(predicates.toArray(new Predicate[]{})).getRestriction();
        };
        Pageable pageable = PageRequest.of(
            request.getPage() != null ? request.getPage() : 0,
            request.getSize() != null ? request.getSize() : 10,
            Sort.by("name").ascending()
        );
        Page<Seller> sellerPage = sellerRepository.findAll(specification, pageable);

        return sellerPage;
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
