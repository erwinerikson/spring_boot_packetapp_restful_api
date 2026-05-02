package id.my.apm.spring_boot_restful_api.interfaces.http.api.areas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.areas.AreaResponse;
import id.my.apm.spring_boot_restful_api.domain.model.areas.CreateAreaRequest;
import id.my.apm.spring_boot_restful_api.domain.model.areas.UpdateAreaRequest;

@RestController
public class AreaRoutes {
    
    @Autowired
    private AreaHandler areaHandler;

    @PostMapping(
        path = "/api/areas",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<AreaResponse> create(User user, @RequestBody CreateAreaRequest request) {
        return areaHandler.create(request);
    }

    @GetMapping(
            path = "/api/areas/{areaCode}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<AreaResponse> get(User user, @PathVariable("areaCode") String areaCode) {
        return areaHandler.get(areaCode);
    }

    @PutMapping(
            path = "/api/areas/{areaCode}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<AreaResponse> update(
        User user,
        @RequestBody UpdateAreaRequest request,
        @PathVariable("areaCode") String areaCode
    ) {
        return areaHandler.update(request, areaCode);
    }
}
