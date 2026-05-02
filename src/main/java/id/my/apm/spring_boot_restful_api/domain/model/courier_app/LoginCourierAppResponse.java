package id.my.apm.spring_boot_restful_api.domain.model.courier_app;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginCourierAppResponse {
    
    private String initial;

    private String name;

    private String token;

    private String tokenExpiredAt;
}
