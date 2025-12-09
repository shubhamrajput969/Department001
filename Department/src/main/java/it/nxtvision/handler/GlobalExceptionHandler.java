package it.nxtvision.handler;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import it.nxtvision.constrants.AppConstants;
import it.nxtvision.exception.DepartmentAlreadyExistsException;

public class GlobalExceptionHandler {
	
@ExceptionHandler(DepartmentAlreadyExistsException.class)
	
	public ResponseEntity<ErrorResponse>
	handlerDepartmentAlreadyExists(DepartmentAlreadyExistsException ex, WebRequest request){
		ErrorResponse error = new ErrorResponse(new Date(),HttpStatus.NOT_FOUND.value(),
				AppConstants.ERROR_DEPARTMENT_ALREADY_FOUND, ex.getMessage(),
				request.getDescription(false));
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

  // Handle validation errors from @Valid in controller
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    // Handle other exceptions globally
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
        ErrorResponse error = new ErrorResponse(new Date(), HttpStatus.INTERNAL_SERVER_ERROR.value(),
                AppConstants.ERROR_INTERNAL_SERVER, ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
