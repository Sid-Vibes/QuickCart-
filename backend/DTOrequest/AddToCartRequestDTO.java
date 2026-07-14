package e_commerce.DTOrequest;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddToCartRequestDTO {

	
	@NotNull(message="Product are requried")
	private Long productId;
	
	@NotNull(message="Quantity are required")
	@Min(value=1, message="Minimum 1 are required")
	@Max(value=100,message="Maximum 100 can be added")
    private Integer quantity;
    
	
	
}
