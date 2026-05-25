package ra.edu.advice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.response.ApiDataResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SecurityException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiDataResponse<?> handleSecurity(
            SecurityException ex
    ) {

        return new ApiDataResponse<>(
                false,
                ex.getMessage(),
                null,
                HttpStatus.FORBIDDEN
        );
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        String message = ex
                .getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return new ApiDataResponse<>(
                false,
                message,
                null,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleRuntime(
            RuntimeException ex
    ) {

        return new ApiDataResponse<>(
                false,
                ex.getMessage(),
                null,
                HttpStatus.BAD_REQUEST
        );
    }
}