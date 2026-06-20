package CDC.CRUD.exception;

import lombok.Getter;
import java.time.LocalDateTime;

// Représente le format JSON renvoyé au client en cas d'erreur
@Getter
public class ErrorResponse {
    private final int status;
    private final String message;
    private final LocalDateTime timestamp;

    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}