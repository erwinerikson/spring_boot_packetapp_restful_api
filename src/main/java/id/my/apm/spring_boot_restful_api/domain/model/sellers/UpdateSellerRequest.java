package id.my.apm.spring_boot_restful_api.domain.model.sellers;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateSellerRequest {
    
    @NotBlank
    @NotNull
    private String id;

    @Size(max = 3)
    private String initCourier;

    @Size(max = 100)
    private String password;

    @Size(max = 100)
    private String name;

    private String address;

    @Size(max = 20)
    private String phone;

    @Size(max = 100)
    private String bankName;

    @Size(max = 50)
    private String bankAccount;

    @Size(max = 100)
    private String accountHolderName;

    @Size(max = 3)
    private String sellerAreaCode;

    @Min(0)
    @Max(1)
    private Integer isActive;
}
