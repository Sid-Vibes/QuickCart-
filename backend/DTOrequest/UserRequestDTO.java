package e_commerce.DTOrequest;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class UserRequestDTO {
    
	@NotBlank(message="FullName required..")
	@Size(min=2,max=100,message="Length of name in b/w 2 to 100")
	private String fullname;
	@NotBlank(message="Email required..")
	@Email(message="proper email format required")
    private String email;
	@NotBlank
	@Size(min=6)
    private String password;
    private String phoneNo;
    private String address;
}
