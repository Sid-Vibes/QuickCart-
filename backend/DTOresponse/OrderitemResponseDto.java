package e_commerce.DTOresponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderitemResponseDto {

	 private Long id;
	    private Long productId;
	    private String productName;
	    private String productSku;
	    private String productImage;
	    private Integer quantity;
	    private double unitPrice;
	    private double subtotal;
}
