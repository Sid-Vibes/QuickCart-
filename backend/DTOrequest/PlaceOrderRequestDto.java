package e_commerce.DTOrequest;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@Builder
@Setter
@Getter
@NoArgsConstructor

public class PlaceOrderRequestDto {

	@NotNull
	 private Long userId;
	 
	@Size(max=500, message="Maximum size is 500")
	 private String notes;
	 
}
