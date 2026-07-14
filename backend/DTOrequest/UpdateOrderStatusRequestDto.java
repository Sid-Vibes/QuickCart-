package e_commerce.DTOrequest;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UpdateOrderStatusRequestDto {

	@NotBlank(message="Not blank OrderStaus")
	private String OrderStatus;
	
	private String notes;
}
