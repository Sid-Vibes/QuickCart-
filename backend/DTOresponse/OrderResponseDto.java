package e_commerce.DTOresponse;

import java.time.LocalDateTime;
import java.util.List;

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
public class OrderResponseDto {

	
	 private Long id;
	    private String orderNumber;
	    private Long userId;
	    private String userName;
	    private String userEmail;
	    private List<OrderitemResponseDto> items;
	    private Integer totalItems;
	    private double totalAmount;
	    private String status;
	    private String notes;
	    private LocalDateTime orderDate;
}
