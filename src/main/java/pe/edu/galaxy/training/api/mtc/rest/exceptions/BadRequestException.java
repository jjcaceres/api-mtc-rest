package pe.edu.galaxy.training.api.mtc.rest.exceptions;

import org.springframework.validation.BindingResult;

import java.util.stream.Collectors;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(BindingResult bindingResult) {
        super(bindingResult.getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", ")));
    }
}
