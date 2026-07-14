package e_commerce.DTOresponse;

import java.time.LocalDateTime;


import com.fasterxml.jackson.annotation.JsonInclude;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponseDTO <T>{
     
	private String message;
	private T obj;
	private LocalDateTime timeStamp;
	private boolean Success;
	private Object errors;
	
	
	public static <T> ApiResponseDTO<T> Success (String message,T obj){
		  return ApiResponseDTO.<T>builder()
				  .message(message)
				  .obj(obj)
				  .timeStamp(LocalDateTime.now())
				  .Success(true)
				  .build();
				  
	}
	public static <T> ApiResponseDTO<T> Success (String message){
		  return ApiResponseDTO.<T>builder()
				  .message(message)
				  .timeStamp(LocalDateTime.now())
				  .Success(true)
				  .build();
				  
	}
	public static <T> ApiResponseDTO<T> Success (T obj){
		  return ApiResponseDTO.<T>builder()
				  .obj(obj)
				  .timeStamp(LocalDateTime.now())
				  .Success(true)
				  .build();
				  
	}
	 public static <T> ApiResponseDTO<T> error(String message) {
	        return ApiResponseDTO.<T>builder()
	                .Success(false)
	                .message(message)
	                .timeStamp(LocalDateTime.now())
	                .build();
	    }

	    public static <T> ApiResponseDTO<T> error(String message, Object errors) {
	        return ApiResponseDTO.<T>builder()
	                .Success(false)
	                .message(message)
	                .errors(errors)
	                .timeStamp(LocalDateTime.now())
	                .build();
	    }
}
