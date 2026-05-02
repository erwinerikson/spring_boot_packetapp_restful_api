package id.my.apm.spring_boot_restful_api.domain.model.couriers;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCourierRequest {
    
    @NotBlank
    @Size(max = 3)
    private String initial;

    @NotBlank
    @Size(max = 100)
    private String username;

    @NotBlank
    @Size(max = 100)
    private String password;

    @NotBlank
    @Size(max = 100)
    private String name;

    private String address;

    @Size(max = 20)
    private String phone;

    @NotBlank
    @Size(max = 3)
    private String courierAreaCode;
}
