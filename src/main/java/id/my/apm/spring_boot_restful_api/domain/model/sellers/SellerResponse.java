package id.my.apm.spring_boot_restful_api.domain.model.sellers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SellerResponse {
    
    private String initCourier;

    private String name;

    private String address;

    private String phone;

    private String bankName;

    private String bankAccount;

    private String accountHolderName;

    private String sellerAreaCode;

    private Integer isActive;
}
