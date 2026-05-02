package id.my.apm.spring_boot_restful_api.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WebResponse<T> {

    private HeaderResponse header;

    private String message;

    private T data;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class HeaderResponse {
        private int statusCode;
        private String responseType;
    }
    
    private PagingResponse paging;
}
