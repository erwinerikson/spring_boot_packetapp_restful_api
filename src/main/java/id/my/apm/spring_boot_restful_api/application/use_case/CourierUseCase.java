package id.my.apm.spring_boot_restful_api.application.use_case;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CourierResponse;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CreateCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.SearchCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.UpdateCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import jakarta.persistence.criteria.Predicate;

@Service
public class CourierUseCase {
    
    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private PacketRepository packetRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public void create(CreateCourierRequest request) {
        validationService.validate(request);

        if (courierRepository.existsById(request.getInitial())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier already created");
        }

        if (Objects.nonNull(courierRepository.findFirstByUsername(request.getUsername()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier username already created");
        }

        Courier courier = new Courier();
        courier.setInitial(request.getInitial());
        courier.setUsername(request.getUsername());
        courier.setPassword(request.getPassword());
        courier.setName(request.getName());
        courier.setAddress(request.getAddress());
        courier.setPhone(request.getPhone());
        courier.setCourierAreaCode(request.getCourierAreaCode());
        courier.setIsActive(1);
        courier.setRegisteredDate(LocalDateTime.now());
        courierRepository.save(courier);
    }

    @Transactional(readOnly = true)
    public CourierResponse get(String initial) {

        Courier courier = courierRepository.findFirstByInitial(initial);

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        return toCourierResponse(courier);
    }

    @Transactional
    public CourierResponse update(UpdateCourierRequest request) {
        validationService.validate(request);

        Courier courier = courierRepository.findFirstByInitial(request.getInitial());

        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        if (Objects.nonNull(request.getPassword())) {
            courier.setPassword(request.getPassword());
        }

        if (Objects.nonNull(request.getName())) {
            courier.setName(request.getName());
        }

        if (Objects.nonNull(request.getAddress())) {
            courier.setAddress(request.getAddress());
        }

        if (Objects.nonNull(request.getPhone())) {
            courier.setPhone(request.getPhone());
        }

        if (Objects.nonNull(request.getCourierAreaCode())) {
            if (!areaRepository.existsById(request.getCourierAreaCode())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Area Code not found");
            }
            courier.setCourierAreaCode(request.getCourierAreaCode());
        }

        if (Objects.nonNull(request.getIsActive())) {
            courier.setIsActive(request.getIsActive());
        }

        courier.setUpdatedAt(LocalDateTime.now());
        courierRepository.save(courier);

        return toCourierResponse(courier);
    }

    @Transactional(readOnly = true)
    public Page<Courier> search(SearchCourierRequest request) {
        Specification<Courier> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (Objects.nonNull(request.getInitial())) {
                predicates.add(builder.like(root.get("initial"), "%" + request.getInitial() + "%"));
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

            return query.where(predicates.toArray(new Predicate[]{})).getRestriction();
        };
        Pageable pageable = PageRequest.of(
            request.getPage() != null ? request.getPage() : 0,
            request.getSize() != null ? request.getSize() : 10,
            Sort.by("name").ascending()
        );
        Page<Courier> couriers = courierRepository.findAll(specification, pageable);

        return couriers;
    }

    @Transactional
    public void delete(String initial) {
        Courier courier = courierRepository.findFirstByInitial(initial);
        if (!Objects.nonNull(courier)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier not found");
        }

        if (Objects.nonNull(packetRepository.findByCourier(courier))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier is still in the packet");
        }

        courierRepository.delete(courier);
    }

    private CourierResponse toCourierResponse(Courier courier) {
        return CourierResponse.builder()
            .initial(courier.getInitial())
            .username(courier.getUsername())
            .name(courier.getName())
            .address(courier.getAddress())
            .phone(courier.getPhone())
            .courierAreaCode(courier.getCourierAreaCode())
            .isActive(courier.getIsActive())
            .build();
    }
}
