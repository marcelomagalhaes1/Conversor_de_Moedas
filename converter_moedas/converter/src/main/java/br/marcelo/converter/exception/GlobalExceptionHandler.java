package br.marcelo.converter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({UnsupportedUnitException.class, NegativeAmountNotAllowedException.class})
    public ResponseEntity<Object> handleBadRequestExceptions(RuntimeException ex) {
        Map<String, Object> body = Map.of(
                "error", "Bad Request",
                "message", ex.getMessage()
        );
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConversionRateNotFoundException.class)
    public ResponseEntity<Object> handleNotFoundExceptions(RuntimeException ex) {
        Map<String, Object> body = Map.of(
                "error", "Not Found",
                "message", ex.getMessage()
        );
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }
}