package id.my.apm.spring_boot_restful_api.interfaces.http.api.areas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import id.my.apm.spring_boot_restful_api.application.use_case.AreaUseCase;
import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.model.areas.AreaResponse;
import id.my.apm.spring_boot_restful_api.domain.model.areas.CreateAreaRequest;
import id.my.apm.spring_boot_restful_api.domain.model.areas.UpdateAreaRequest;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class AreaHandler {
    
    @Autowired
    private AreaUseCase useCase;

    public WebResponse<AreaResponse> create(CreateAreaRequest request) {
        useCase.create(request);

        AreaResponse areaData =
            AreaResponse.builder()
                .areaCode(request.getAreaCode())
                .region(request.getRegion())
                .isActive(1)
                .build();

        return WebResponse.<AreaResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(201)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(areaData)
            .build();
    }

    public WebResponse<AreaResponse> get(@PathVariable("areaCode") String areaCode) {
        AreaResponse areaResponse = useCase.get(areaCode);

        AreaResponse areaData =
            AreaResponse.builder()
                .areaCode(areaResponse.getAreaCode())
                .region(areaResponse.getRegion())
                .isActive(areaResponse.getIsActive())
                .build();

        return WebResponse.<AreaResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(areaData)
            .build();
    }

    public WebResponse<AreaResponse> update(
        @RequestBody UpdateAreaRequest request,
        @PathVariable("areaCode") String areaCode
    ) {
        request.setAreaCode(areaCode);
        AreaResponse areaResponse = useCase.update(request, areaCode);

        AreaResponse areaData =
            AreaResponse.builder()
                .areaCode(areaResponse.getAreaCode())
                .region(areaResponse.getRegion())
                .isActive(areaResponse.getIsActive())
                .build();

        return WebResponse.<AreaResponse>builder()
            .header(WebResponse.HeaderResponse.builder()
                .statusCode(200)
                .responseType("application/json")
                .build())
            .message("Success")
            .data(areaData)
            .build();
    }
}
