package e_commerce.DTOrequest;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 @Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequestDTO {
    
		
		@NotBlank(message="name of product required")
		@Size(min=2,max=100)
		private String name;
		
		@Size(max=1000)
	    private String description;
		
		@NotNull
		@Min(value=0, message="price can not negative")
	    private Double price;
		
		@NotNull
	    @Min(value=0, message = "Quantity can not be negative")
	    private Integer stockQuantity;
		
		@Size(max=200)
	    private String category;
		
		@Size(max=100)
	    private String brand;
		
		@Size(max=500)
	    private String imageUrl;
		
        @NotBlank
	    private String Sku;
		
		@Builder.Default
	    private Boolean available=true;
	    
	
}
