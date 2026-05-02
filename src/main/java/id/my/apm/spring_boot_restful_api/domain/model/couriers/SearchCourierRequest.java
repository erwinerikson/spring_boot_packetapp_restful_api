package id.my.apm.spring_boot_restful_api.domain.model.couriers;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchCourierRequest {
    
    private String initial;

    private String name;

    private String address;

    private String phone;

    @NotNull
    private Integer page;

    @NotNull
    private Integer size;
}
