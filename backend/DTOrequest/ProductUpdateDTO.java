package e_commerce.DTOrequest;


import jakarta.validation.constraints.Min;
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
public class ProductUpdateDTO {
  
	@Size(min=2,max=100)
	private String name;
	
	@Size(max=1000)
    private String description;
	
	 @Min(value=0, message="can not be negative")
    private Double price;
	
    @Min(value=0, message="can not be negative")
    private Integer stockQuantity;
	
	@Size(max=200)
    private String category;
	
	@Size(max=100)
    private String brand;
	
	@Size(max=500)
    private String imageUrl;
	
    
    private String sku;
	
    @Builder.Default
    private Boolean available=true;
    

}
