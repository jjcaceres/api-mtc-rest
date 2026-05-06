package pe.edu.galaxy.training.api.mtc.rest.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
