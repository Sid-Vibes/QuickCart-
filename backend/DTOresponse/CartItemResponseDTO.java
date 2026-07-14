package e_commerce.DTOresponse;

import java.time.LocalDateTime;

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

public class CartItemResponseDTO {
   
	private Long id;
	private Long productId;
	private String productName;
	private String productSku;
	private String productImg;
	private double unitPrice;
	private Integer quantity;
    private double subtotal;
    private Integer availableStock;
    private LocalDateTime addedAt;
}
