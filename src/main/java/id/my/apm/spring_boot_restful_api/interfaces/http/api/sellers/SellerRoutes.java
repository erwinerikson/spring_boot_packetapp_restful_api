package id.my.apm.spring_boot_restful_api.interfaces.http.api.sellers;

import org.springframework.http.MediaType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import id.my.apm.spring_boot_restful_api.domain.model.sellers.CreateSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.SellerResponse;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.UpdateSellerRequest;

@RestController
public class SellerRoutes {
    
    @Autowired
    private SellerHandler sellerHandler;

    @PostMapping(
        path = "/api/sellers",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<SellerResponse> create(User user, @RequestBody CreateSellerRequest request) {
        return sellerHandler.create(request);
    }

    @GetMapping(
            path = "/api/seller/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<SellerResponse> get(User user, @PathVariable("id") String id) {
        return sellerHandler.get(id);
    }

    @GetMapping(
            path = "/api/sellers",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<List<SellerResponse>> search(
        User user,
        @RequestParam(value = "initCourier", required = false) String initCourier,
        @RequestParam(value = "name", required = false) String name,
        @RequestParam(value = "address", required = false) String address,
        @RequestParam(value = "phone", required = false) String phone,
        @RequestParam(value = "sellerAreaCode", required = false) String sellerAreaCode,
        @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
        @RequestParam(value = "size", required = false, defaultValue = "10") Integer size
    ) {
        return sellerHandler.search(initCourier, name, address, phone, sellerAreaCode, page, size);
    }

    @PutMapping(
            path = "/api/sellers/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<SellerResponse> update(
        User user,
        @RequestBody UpdateSellerRequest request,
        @PathVariable("id") String id
    ) {
        return sellerHandler.update(request, id);
    }

    @DeleteMapping(
            path = "/api/sellers/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<SellerResponse> delete(User user, @PathVariable("id") String id) {
        return sellerHandler.delete(id);
    }
}
