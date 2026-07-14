package e_commerce.Service;

import java.util.List;

import e_commerce.DTOrequest.PlaceOrderRequestDto;
import e_commerce.DTOrequest.UpdateOrderStatusRequestDto;
import e_commerce.DTOresponse.OrderResponseDto;
import e_commerce.DTOresponse.PageResponseDTO;

public interface OrderService {

	  OrderResponseDto placeOrder(PlaceOrderRequestDto placeOrderRequestDTO);

	    OrderResponseDto getOrderById(Long orderId);

	    OrderResponseDto getOrderByOrderNumber(String orderNumber);

	    List<OrderResponseDto> getOrdersByUserId(Long userId);

	    PageResponseDTO<OrderResponseDto> getAllOrdersPaginated(int page, int size, String sortBy, String sortDir);

	    List<OrderResponseDto> getOrdersByStatus(String status);

	    OrderResponseDto updateOrderStatus(Long orderId, UpdateOrderStatusRequestDto updateOrderStatusRequestDTO);

	    OrderResponseDto cancelOrder(Long orderId, String reason);

	    PageResponseDTO<OrderResponseDto> searchOrders(String keyword, int page, int size);
}
