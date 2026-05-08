package com.example.carservice.globalexception;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;

import com.example.carservice.dto.ErrorResponse;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class Global {

@ExceptionHandler(CarNotFoundException.class)
public ResponseEntity<ErrorResponse> carNotFound(
        CarNotFoundException ex,
        HttpServletRequest request) {

    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            HttpStatus.NOT_FOUND.value(),
            List.of(ex.getMessage()),
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(errorResponse);
}

// Endpoint does not exist | `NoResourceFoundException`            | 404  
    @ExceptionHandler(NoResourceFoundException.class)
public ResponseEntity<ErrorResponse> handleNoResourceFound(
        NoResourceFoundException ex,
        HttpServletRequest request) {

    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            HttpStatus.NOT_FOUND.value(),
            List.of("Endpoint does not exist"),
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(errorResponse);
}

// Parameter type wrong    | `MethodArgumentTypeMismatchException` | 400  
@ExceptionHandler(MethodArgumentTypeMismatchException.class)//--wrong type in URL/param
public ResponseEntity<ErrorResponse> handleTypeMismatch(
        MethodArgumentTypeMismatchException ex,
        HttpServletRequest request) {

    String message = ex.getName() + " must be of type " +
            ex.getRequiredType().getSimpleName();

    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            HttpStatus.BAD_REQUEST.value(),
            List.of(message),
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.badRequest().body(errorResponse);
}

@ExceptionHandler(MethodArgumentNotValidException.class)// ---------valiodating request body
public ResponseEntity<ErrorResponse> handleValidationException(
        MethodArgumentNotValidException ex,
        HttpServletRequest request) {

    List<String> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> error.getField() + ": " + error.getDefaultMessage())
            .toList();

if (errors.isEmpty()) {
    errors = List.of("Validation failed");
}
    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            HttpStatus.BAD_REQUEST.value(),
            errors,
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.badRequest().body(errorResponse);
}

// when validating @RequestParam, @PathVariable, or method params with @Validated.
@ExceptionHandler(ConstraintViolationException.class)
public ResponseEntity<ErrorResponse> handleConstraintViolation(
        ConstraintViolationException ex,
        HttpServletRequest request) {

    List<String> errors = ex.getConstraintViolations()
            .stream()
            .map(v -> v.getPropertyPath() + ": " + v.getMessage())
            .toList();

    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            HttpStatus.BAD_REQUEST.value(),
            errors,
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.badRequest().body(errorResponse);
}
//-----(DATABASE layer) @Column(unique = true)
@ExceptionHandler(DataIntegrityViolationException.class)
public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(
        DataIntegrityViolationException ex,
        HttpServletRequest request) {

    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.CONFLICT.getReasonPhrase(),
            HttpStatus.CONFLICT.value(),
            List.of("Database constraint violation"),
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(errorResponse);
}
@ExceptionHandler(Exception.class)
public ResponseEntity<ErrorResponse> handleGeneralException(
        Exception ex,
        HttpServletRequest request) {

    ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            List.of("Unexpected error occurred"),
            request.getRequestURI(),
            Instant.now()
    );

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(errorResponse);
}

}


// | Situation               | Exception                             | Status |
// | ----------------------- | ------------------------------------- | ------ |
// | Endpoint does not exist | `NoResourceFoundException`            | 404    |
// | Parameter type wrong    | `MethodArgumentTypeMismatchException` | 400    |

// {
//   "error": "Bad Request",
//   "status": 400,
//   "messages": [
//     "username: Username is required",
//     "email: Invalid email"
//   ],
//   "path": "/api/users",
//   "timestamp": "2026-03-10T14:00:00Z"
// }

        // Single error messgae
//     @ExceptionHandler(MethodArgumentNotValidException.class)
//     public ResponseEntity<ErrorResponse> handleValidationException(
//             MethodArgumentNotValidException ex,
//             HttpServletRequest request) {

//         FieldError fieldError = ex.getBindingResult()
//                 .getFieldErrors()
//                 .get(0);

//         String message = fieldError.getField() + ": " + fieldError.getDefaultMessage();

//         ErrorResponse response = new ErrorResponse(
//                 "Bad Request",
//                 HttpStatus.BAD_REQUEST.value(),
//                 message,
//                 request.getRequestURI(),
//                 Instant.now()
//         );

//         return ResponseEntity.badRequest().body(response);
//     }


        // @ExceptionHandler(MethodArgumentNotValidException.class)
        // public ResponseEntity<ErrorResponse> handleValidationException(
        //         MethodArgumentNotValidException ex,
        //         HttpServletRequest request) {

        //     String errorMessage = ex.getBindingResult()
        // //        List<String> errors = ex.getBindingResult()

        //             .getFieldErrors()
        //             .stream()
        //             .map(FieldError::getDefaultMessage)
        //             .findFirst()
        //             .orElse("Validation failed");

        //     ErrorResponse errorResponse = new ErrorResponse(
        //             "Bad Request",
        //             HttpStatus.BAD_REQUEST.value(),
        //             errorMessage,
        //         //       errors.toString(),
        //             request.getRequestURI(),
        //             Instant.now()
        //     );

        //     return ResponseEntity.badRequest() .body(errorResponse);
        // }

