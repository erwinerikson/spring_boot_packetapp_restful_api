package id.my.apm.spring_boot_restful_api.domain.model.sellers;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchSellerRequest {
    
    private String initCourier;

    private String name;

    private String address;

    private String phone;

    private String sellerAreaCode;

    @NotNull
    private Integer page;

    @NotNull
    private Integer size;
}
