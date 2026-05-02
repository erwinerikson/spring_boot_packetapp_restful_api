package id.my.apm.spring_boot_restful_api.domain.model.areas;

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
public class CreateAreaRequest {
    
    @NotBlank
    @Size(max = 3)
    private String areaCode;

    @NotBlank
    private String region;
}
