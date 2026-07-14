package e_commerce.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import e_commerce.DTOrequest.PlaceOrderRequestDto;
import e_commerce.DTOrequest.UpdateOrderStatusRequestDto;
import e_commerce.DTOresponse.ApiResponseDTO;
import e_commerce.DTOresponse.OrderResponseDto;
import e_commerce.DTOresponse.PageResponseDTO;
import e_commerce.Service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {
   
	
	
	  private final OrderService orderService;

	    @PostMapping
	    public ResponseEntity<ApiResponseDTO<OrderResponseDto>> placeOrder(
	            @Valid @RequestBody PlaceOrderRequestDto placeOrderRequestDTO) {
	        OrderResponseDto order = orderService.placeOrder(placeOrderRequestDTO);
	        return new ResponseEntity<>(
	                ApiResponseDTO.Success("Order placed successfully", order),
	                HttpStatus.CREATED);
	    }

	  
	    @GetMapping("/{orderId}")
	    public ResponseEntity<ApiResponseDTO<OrderResponseDto>> getOrderById(@PathVariable Long orderId) {
	        OrderResponseDto order = orderService.getOrderById(orderId);
	        return ResponseEntity.ok(ApiResponseDTO.Success(order));
	    }


	    @GetMapping("/number/{orderNumber}")
	    public ResponseEntity<ApiResponseDTO<OrderResponseDto>> getOrderByOrderNumber(
	            @PathVariable String orderNumber) {
	        OrderResponseDto order = orderService.getOrderByOrderNumber(orderNumber);
	        return ResponseEntity.ok(ApiResponseDTO.Success(order));
	    }

	    // GET /api/orders/user/{userId}
	    @GetMapping("/user/{userId}")
	    public ResponseEntity<ApiResponseDTO<List<OrderResponseDto>>> getOrdersByUserId(
	            @PathVariable Long userId) {
	        List<OrderResponseDto> orders = orderService.getOrdersByUserId(userId);
	        return ResponseEntity.ok(ApiResponseDTO.Success("Fetched " + orders.size() + " orders", orders));
	    }

	    //Get all orders (paginated)
	    @GetMapping
	    public ResponseEntity<ApiResponseDTO<PageResponseDTO<OrderResponseDto>>> getAllOrdersPaginated(
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "10") int size,
	            @RequestParam(defaultValue = "orderDate") String sortBy,
	            @RequestParam(defaultValue = "desc") String sortDir) {
	        PageResponseDTO<OrderResponseDto> orders = orderService.getAllOrdersPaginated(page, size, sortBy, sortDir);
	        return ResponseEntity.ok(ApiResponseDTO.Success(orders));
	    }

	    //Get orders by status
	    @GetMapping("/status/{status}")
	    public ResponseEntity<ApiResponseDTO<List<OrderResponseDto>>> getOrdersByStatus(
	            @PathVariable String status) {
	        List<OrderResponseDto> orders = orderService.getOrdersByStatus(status);
	        return ResponseEntity.ok(ApiResponseDTO.Success(orders));
	    }

	    //Update order status
	    @PatchMapping("/{orderId}/status")
	    public ResponseEntity<ApiResponseDTO<OrderResponseDto>> updateOrderStatus(
	            @PathVariable Long orderId,
	            @Valid @RequestBody UpdateOrderStatusRequestDto updateOrderStatusRequestDTO) {
	        OrderResponseDto order = orderService.updateOrderStatus(orderId, updateOrderStatusRequestDTO);
	        return ResponseEntity.ok(ApiResponseDTO.Success("Order status updated successfully", order));
	    }

	    //Cancel order
	    @PostMapping("/{orderId}/cancel")
	    public ResponseEntity<ApiResponseDTO<OrderResponseDto>> cancelOrder(
	            @PathVariable Long orderId,
	            @RequestParam(required = false, defaultValue = "Customer requested cancellation") String reason) {
	        OrderResponseDto order = orderService.cancelOrder(orderId, reason);
	        return ResponseEntity.ok(ApiResponseDTO.Success("Order cancelled successfully", order));
	    }

	    // Search orders
	    @GetMapping("/search")
	    public ResponseEntity<ApiResponseDTO<PageResponseDTO<OrderResponseDto>>> searchOrders(
	            @RequestParam String keyword,
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "10") int size) {
	        PageResponseDTO<OrderResponseDto> orders = orderService.searchOrders(keyword, page, size);
	        return ResponseEntity.ok(ApiResponseDTO.Success(orders));
	    }
}
