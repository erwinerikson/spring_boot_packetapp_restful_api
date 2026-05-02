package id.my.apm.spring_boot_restful_api.interfaces.http.api.couriers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CourierResponse;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CreateCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.UpdateCourierRequest;

@RestController
public class CourierRoutes {
    
    @Autowired
    private CourierHandler courierHandler;

    @PostMapping(
        path = "/api/couriers",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<CourierResponse> create(User user, @RequestBody CreateCourierRequest request) {
        return courierHandler.create(request);
    }

    @GetMapping(
            path = "/api/courier/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<CourierResponse> get(User user, @PathVariable("initial") String initial) {
        return courierHandler.get(initial);
    }

    @GetMapping(
            path = "/api/couriers",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<CourierResponse>> search(
        User user,
        @RequestParam(value = "initial", required = false) String initial,
        @RequestParam(value = "name", required = false) String name,
        @RequestParam(value = "address", required = false) String address,
        @RequestParam(value = "phone", required = false) String phone,
        @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
        @RequestParam(value = "size", required = false, defaultValue = "10") Integer size
    ) {
        return courierHandler.search(initial, name, address, phone, page, size);
    }

    @PutMapping(
            path = "/api/couriers/{initial}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<CourierResponse> update(
        User user,
        @RequestBody UpdateCourierRequest request,
        @PathVariable("initial") String initial
    ) {
        return courierHandler.update(request, initial);
    }

    @DeleteMapping(
            path = "/api/couriers/{initial}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<CourierResponse> delete(User user, @PathVariable("initial") String initial) {
        return courierHandler.delete(initial);
    }
}
