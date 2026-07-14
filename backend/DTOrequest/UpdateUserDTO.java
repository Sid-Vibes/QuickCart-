package e_commerce.DTOrequest;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class UpdateUserDTO {
  
    @Size(min = 3, max = 100, message = "Full name must be between 3 and 100 characters")
	private String fullName;
    @Email(message = "Invailed Email")
	private String email;
    @Size(min = 3, max = 255, message = "not more than 255")
	private String address;
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be exactly 10 digits")
	private String phone;
    @Size(min = 6, message = "min 6 char")
	private String password;
	
}
