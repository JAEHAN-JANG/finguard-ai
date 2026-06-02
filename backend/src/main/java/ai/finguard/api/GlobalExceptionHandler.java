package ai.finguard.api;

import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ApiErrorResponse> handleValidation(
      MethodArgumentNotValidException exception,
      HttpServletRequest request) {
    String fieldNames = exception.getBindingResult().getFieldErrors().stream()
        .map(FieldError::getField)
        .distinct()
        .sorted()
        .reduce((left, right) -> left + ", " + right)
        .orElse("request");

    return error(
        HttpStatus.BAD_REQUEST,
        "Request validation failed for: " + fieldNames + ".",
        request.getRequestURI());
  }

  @ExceptionHandler(NoSuchElementException.class)
  ResponseEntity<ApiErrorResponse> handleNotFound(HttpServletRequest request) {
    return error(HttpStatus.NOT_FOUND, "Requested review resource was not found.", request.getRequestURI());
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  ResponseEntity<ApiErrorResponse> handleTypeMismatch(HttpServletRequest request) {
    return error(HttpStatus.BAD_REQUEST, "Request path or query parameter has an invalid format.", request.getRequestURI());
  }

  @ExceptionHandler(Exception.class)
  ResponseEntity<ApiErrorResponse> handleUnexpected(HttpServletRequest request) {
    return error(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected server error.", request.getRequestURI());
  }

  private ResponseEntity<ApiErrorResponse> error(HttpStatus status, String message, String path) {
    return ResponseEntity.status(status)
        .body(new ApiErrorResponse(Instant.now(), status.value(), status.getReasonPhrase(), message, path));
  }
}
