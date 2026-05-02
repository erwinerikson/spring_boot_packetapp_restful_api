package id.my.apm.spring_boot_restful_api.domain.model.couriers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourierResponse {
    
    private String initial;

    private String username;

    private String name;

    private String address;

    private String phone;

    private String courierAreaCode;

    private Integer isActive;
}
