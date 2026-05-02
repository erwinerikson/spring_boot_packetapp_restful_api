package id.my.apm.spring_boot_restful_api.application.use_case;

import java.time.LocalDateTime;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.model.areas.AreaResponse;
import id.my.apm.spring_boot_restful_api.domain.model.areas.CreateAreaRequest;
import id.my.apm.spring_boot_restful_api.domain.model.areas.UpdateAreaRequest;
import id.my.apm.spring_boot_restful_api.domain.validation.ValidationService;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AreaUseCase {
    
    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public void create(CreateAreaRequest request) {
        validationService.validate(request);

        if (areaRepository.existsById(request.getAreaCode())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Area Code already created");
        }

        Area area = new Area();
        area.setAreaCode(request.getAreaCode());
        area.setRegion(request.getRegion());
        area.setIsActive(1);
        areaRepository.save(area);
    }

    @Transactional(readOnly = true)
    public AreaResponse get(String areaCode) {

        Area area = areaRepository.findByAreaCode(areaCode);
        
        if (!Objects.nonNull(area)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Area not found");
        }

        return toAreaResponse(area);
    }

    @Transactional
    public AreaResponse update(UpdateAreaRequest request, String areaCode) {
        validationService.validate(request);

        Area area = areaRepository.findByAreaCode(areaCode);

        if (!Objects.nonNull(area)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Area not found");
        }

        if (Objects.nonNull(request.getRegion())) {
            area.setRegion(request.getRegion());
        }

        if (Objects.nonNull(request.getIsActive())) {
            area.setIsActive(request.getIsActive());
        }

        area.setUpdatedAt(LocalDateTime.now());
        areaRepository.save(area);

        return toAreaResponse(area);
    }

    private AreaResponse toAreaResponse(Area area) {
        return AreaResponse.builder()
            .areaCode(area.getAreaCode())
            .region(area.getRegion())
            .isActive(area.getIsActive())
            .build();
    }
}
