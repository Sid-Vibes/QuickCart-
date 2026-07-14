package e_commerce.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import e_commerce.DTOrequest.AddToCartRequestDTO;
import e_commerce.DTOrequest.UpdateCartItemRequestDTO;
import e_commerce.DTOresponse.ApiResponseDTO;
import e_commerce.DTOresponse.CartItemResponseDTO;
import e_commerce.DTOresponse.CartResponseDTO;
import e_commerce.Service.impl.CartServiceImpl;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins="*")
public class CartController {
   
	 private CartServiceImpl serv;

	 public CartController(CartServiceImpl serv) {
		this.serv = serv;
	 }
	 
	 @GetMapping("/{userId}")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> getCart(@PathVariable Long userId){
		 
		 CartResponseDTO dto = serv.getCartByUserId(userId);
		 
		 return ResponseEntity.ok(ApiResponseDTO.Success(dto));
	 }
	 @PostMapping("/{userId}/Items")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> addItemToCart(@PathVariable Long userId, @Valid @RequestBody AddToCartRequestDTO dto){
		 CartResponseDTO DTO = serv.addItemToCart(userId, dto);
		 return ResponseEntity.ok(ApiResponseDTO.Success("Items Added Successfully", DTO));
		 
	 }
	 @PutMapping("/{userId}/Items/{cartItemId}")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> updateItemToCart(@PathVariable Long userId,@PathVariable Long cartItemId, @Valid @RequestBody UpdateCartItemRequestDTO dto){
		 CartResponseDTO DTO = serv.updateCartItem(userId, cartItemId, dto);
		 return ResponseEntity.ok(ApiResponseDTO.Success("Items Update Successfully", DTO));
		 
	 }
	 @DeleteMapping("/{userId}/Items/{cartItemId}")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> removeItemToCart(@PathVariable Long userId,@PathVariable Long cartItemId){
		 CartResponseDTO DTO = serv.removeItemFromCart(userId, cartItemId);
		 return ResponseEntity.ok(ApiResponseDTO.Success("Items Removed Successfully", DTO));
		 
	 }
	 @DeleteMapping("/{userId}/clear")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> clearCart(@PathVariable Long userId){
		 CartResponseDTO DTO = serv.clearCart(userId);
		 return ResponseEntity.ok(ApiResponseDTO.Success("Clear cart Successfully", DTO));
		 
	 }
	 @GetMapping("/{userId}/Items/{cartItemId}")
	 public ResponseEntity<ApiResponseDTO<CartItemResponseDTO>> getCartItem(@PathVariable Long userId,@PathVariable Long cartItemId){
		 CartItemResponseDTO dto = serv.getCartItem(userId, cartItemId);
		 return ResponseEntity.ok(ApiResponseDTO.Success(dto));
	 }
	 
	 @GetMapping("/{userId}/check-product/{productId}")
	 public ResponseEntity<ApiResponseDTO<Boolean>> isProductinCart(@PathVariable Long userId,@PathVariable Long productId){
		 Boolean dto = serv.isProductInCart(userId, productId);
		 return ResponseEntity.ok(ApiResponseDTO.Success(dto?"product is present":"not present"));
	 }
	 
	 @PatchMapping("/{userId}/product/{productId}/increment")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> incrementQuantiity(@PathVariable Long userId,@PathVariable Long productId){
		  CartResponseDTO dto = serv.incrementItemQuantity(userId, productId, 1);
		 return ResponseEntity.ok(ApiResponseDTO.Success("qauntity increment", dto));
	 }
	 
	 @PatchMapping("/{userId}/product/{productId}/decrement")
	 public ResponseEntity<ApiResponseDTO<CartResponseDTO>> decrementQuantiity(@PathVariable Long userId,@PathVariable Long productId){
		  CartResponseDTO dto = serv.incrementItemQuantity(userId, productId, -1);
		 return ResponseEntity.ok(ApiResponseDTO.Success("qauntity decrement", dto));
	 }
	 
	 
	 
}
