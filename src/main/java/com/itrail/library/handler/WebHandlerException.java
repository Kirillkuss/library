package com.itrail.library.handler;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import com.itrail.library.response.BaseError;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

//extends ResponseEntityExceptionHandler
@Slf4j
@ControllerAdvice
public class WebHandlerException   {

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<BaseError> errBaseResponse( Throwable ex ){
        if ( ex instanceof NoResourceFoundException) {
            throw (RuntimeException) ex;
        }
        return ResponseEntity.internalServerError()
                             .body( new BaseError( 500, ex.getMessage() ));
    }

    @ExceptionHandler( NoSuchElementException.class )
    public ResponseEntity<BaseError> errBaseResponse( NoSuchElementException ex ){
        return ResponseEntity.status( HttpStatus.NOT_FOUND )
                             .body( new BaseError( 404, ex.getMessage() ));
    }

    @ExceptionHandler( IllegalArgumentException.class )
    public ResponseEntity<BaseError> errBaseResponse( IllegalArgumentException ex ){
        return ResponseEntity.badRequest()
                             .body( new BaseError( 400, ex.getMessage() ));
    }

    // Ошибы bean-validation телезапроса (@Valid + @RequestBody) -> 400 вместо 500
    @ExceptionHandler( MethodArgumentNotValidException.class )
    public ResponseEntity<BaseError> errBaseResponse( MethodArgumentNotValidException ex ){
        String message = ex.getBindingResult().getFieldErrors().stream()
                           .map( error -> error.getField() + ": " + error.getDefaultMessage() )
                           .collect( Collectors.joining("; ") );
        log.warn("Validation failed: {}", message);
        return ResponseEntity.badRequest()
                             .body( new BaseError( 400, message ));
    }

    // Ошибы bean-validation параметров метода (@Validated + @PathVariable) -> 400 вместо 500
    @ExceptionHandler( HandlerMethodValidationException.class )
    public ResponseEntity<BaseError> errBaseResponse( HandlerMethodValidationException ex ){
        String message = ex.getAllValidationResults().stream()
                           .flatMap( result -> result.getResolvableErrors().stream() )
                           .map( error -> String.valueOf( error.getDefaultMessage() ) )
                           .collect( Collectors.joining("; ") );
        log.warn("Validation failed: {}", message);
        return ResponseEntity.badRequest()
                             .body( new BaseError( 400, message ));
    }

    @ExceptionHandler( ConstraintViolationException.class )
    public ResponseEntity<BaseError> errBaseResponse( ConstraintViolationException ex ){
        String message = ex.getConstraintViolations().stream()
                           .map( violation -> violation.getMessage() )
                           .collect( Collectors.joining("; ") );
        log.warn("Constraint violation: {}", message);
        return ResponseEntity.badRequest()
                             .body( new BaseError( 400, message ));
    }

}
