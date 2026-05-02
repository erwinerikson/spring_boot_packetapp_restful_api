package id.my.apm.spring_boot_restful_api.commons.exceptions;

public class ApiException extends RuntimeException {
    
    public ApiException(String message) {
        super(message);
    }
}
