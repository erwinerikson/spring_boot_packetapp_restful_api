package id.my.apm.spring_boot_restful_api.domain.model.couriers;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateCourierRequest {
    
    @Size(max = 3)
    private String initial;

    @Size(max = 100)
    private String password;
    
    @Size(max = 100)
    private String name;

    private String address;

    @Size(max = 20)
    private String phone;
    
    @Size(max = 3)
    private String courierAreaCode;

    @Min(0)
    @Max(1)
    private Integer isActive;
}
