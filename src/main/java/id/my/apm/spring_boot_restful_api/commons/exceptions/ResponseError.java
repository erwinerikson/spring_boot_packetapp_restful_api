package id.my.apm.spring_boot_restful_api.commons.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ResponseError {
    
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<WebResponse<String>> constraintViolationException(ConstraintViolationException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(WebResponse.<String>builder()
                .header(WebResponse.HeaderResponse.builder()
                    .statusCode(400)
                    .responseType("application/json")
                    .build())
                .message(exception.getMessage())
                .build());
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<WebResponse<String>> apiException(ResponseStatusException exception) {
        HttpStatusCode httpStatus = exception.getStatusCode();
        int statusCode = 0;

        try {
            statusCode = Integer.parseInt(httpStatus.toString().substring(0, 3));
        } catch (Exception e) {
            statusCode = 500;
        }

        return ResponseEntity.status(exception.getStatusCode())
                .body(WebResponse.<String>builder()
                .header(WebResponse.HeaderResponse.builder()
                    .statusCode(statusCode)
                    .responseType("application/json")
                    .build())
                .message(exception.getReason())
                .build());
    }
}
