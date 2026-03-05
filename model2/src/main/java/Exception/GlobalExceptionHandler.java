package Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalExceptionHandler {
    ResponseEntity<?> handleException(ResourceNotFoundException re){
        return ResponseEntity.status(404).body(re.getMessage());
    }

    
}
