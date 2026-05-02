package id.my.apm.spring_boot_restful_api.domain.model.areas;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateAreaRequest {
    
    @Size(max = 3)
    private String areaCode;

    private String region;

    @Min(0)
    @Max(1)
    private Integer isActive;
}
