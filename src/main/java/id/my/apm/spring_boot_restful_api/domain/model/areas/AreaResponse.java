package id.my.apm.spring_boot_restful_api.domain.model.areas;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AreaResponse {
    
    private String areaCode;

    private String region;

    private Integer isActive;
}
