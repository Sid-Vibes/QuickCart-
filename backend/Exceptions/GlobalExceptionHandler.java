package e_commerce.Exceptions;

import java.time.LocalDateTime;

import javax.naming.InsufficientResourcesException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(ResourceNotFoundException.class)
	 public ResponseEntity<ErrorResponse>handleResourceNotFound(ResourceNotFoundException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.NOT_FOUND.value())
				                       .error("Not Found")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
		 
	 }
	 
	 
	 @ExceptionHandler(DuplicateResourceException.class)
	 public ResponseEntity<ErrorResponse>handleDuplicateResourceException(DuplicateResourceException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.CONFLICT.value())
				                       .error("Conflict")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
		 
	 }
	 
	 @ExceptionHandler(InsufficientStockException.class)
	 public ResponseEntity<ErrorResponse>InsufficientStockException(InsufficientResourcesException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.BAD_REQUEST.value())
				                       .error("Insufficient")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
		 
	 }
	 @ExceptionHandler(EmptyCardException.class)
	 public ResponseEntity<ErrorResponse>EmptyCardExceptiionException(EmptyCardException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.BAD_REQUEST.value())
				                       .error("Empty")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
		 
	 }
	 @ExceptionHandler(InvalidOperationException.class)
	 public ResponseEntity<ErrorResponse>InvaildOperationException(InvalidOperationException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.BAD_REQUEST.value())
				                       .error("Invalid")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
		 
	 }
	 @ExceptionHandler(MethodArgumentTypeMismatchException.class)
	 public ResponseEntity<ErrorResponse>HhandleMisMatchException(MethodArgumentTypeMismatchException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.BAD_REQUEST.value())
				                       .error("Mis Match")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
		 
	 }
	 
	 @ExceptionHandler(IllegalArgumentException.class)
	 public ResponseEntity<ErrorResponse>handleIllegalException(IllegalArgumentException ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.BAD_REQUEST.value())
				                       .error("Invalid illgeal")
				                       .message(ex.getMessage())
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
		 
	 }
	 
	 
	 @ExceptionHandler(Exception.class)
	 public ResponseEntity<ErrorResponse>handleException(Exception ex,HttpServletRequest request){
		 
		 ErrorResponse errorResponse = ErrorResponse.builder()
				                       .timestamp(LocalDateTime.now())
				                       .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
				                       .error("Internal server error")
				                       .message("Please TRY AGAIN")
				                       .path(request.getRequestURI())
				                       .build();
		 
		 return new ResponseEntity<>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
		 
	 }
	 
	 
}
