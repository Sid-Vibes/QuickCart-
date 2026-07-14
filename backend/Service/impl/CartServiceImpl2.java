package e_commerce.Service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import e_commerce.DTOrequest.AddToCartRequestDTO;
import e_commerce.DTOrequest.UpdateCartItemRequestDTO;
import e_commerce.DTOresponse.CartItemResponseDTO;
import e_commerce.DTOresponse.CartResponseDTO;
import e_commerce.Entity.Cart;
import e_commerce.Entity.CartItem;
import e_commerce.Entity.Product;
import e_commerce.Exceptions.InsufficientStockException;
import e_commerce.Exceptions.ResourceNotFoundException;
import e_commerce.Repository.CartRepository;
import e_commerce.Repository.CartitemRepository;
import e_commerce.Repository.ProductRepository;
import e_commerce.Service.CartService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class CartServiceImpl2  implements CartService {
   
	  private final CartRepository cartRepository;
	    private final CartitemRepository cartItemRepository;
	    private final ProductRepository productRepository;

	    private Cart getCart(Long userId) {

	        Optional<Cart> optional = cartRepository.findByUserIdwithitems(userId);

	        if (!optional.isPresent()) {
	            throw new ResourceNotFoundException("Cart", "userId", userId);
	        }

	        return optional.get();
	    }

	    private Product findProductById(Long productId) {

	        Optional<Product> optional = productRepository.findById(productId);

	        if (!optional.isPresent()) {
	            throw new ResourceNotFoundException("Product", "id", productId);
	        }

	        return optional.get();
	    }

	    private CartItem findCartItemById(Long cartItemId) {

	        Optional<CartItem> optional = cartItemRepository.findById(cartItemId);

	        if (!optional.isPresent()) {
	            throw new ResourceNotFoundException("CartItem", "id", cartItemId);
	        }

	        return optional.get();
	    }

	    private void validateProductAvailability(Product product, int requestedQuantity) {

	        if (!product.getAvailable()) {
	            throw new InsufficientStockException(product.getName() + " is not available");
	        }

	        if (product.getStockQuantity() < requestedQuantity) {
	            throw new InsufficientStockException(
	                    "Insufficient stock for " + product.getName() +
	                            ". Available: " + product.getStockQuantity() +
	                            ", Requested: " + requestedQuantity);
	        }
	    }

	    private CartResponseDTO mapToCartResponseDTO(Cart cart) {

	        List<CartItemResponseDTO> items = new ArrayList<CartItemResponseDTO>();

	        for (CartItem cartItem : cart.getCartItems()) {
	            items.add(mapToCartItemResponseDTO(cartItem));
	        }

	        return CartResponseDTO.builder()
	                .id(cart.getId())
	                .userId(cart.getUser().getId())
	                .userName(cart.getUser().getFullname())
	                .items(items)
	                .totalItems(cart.getTotalItems())
	                .totalAmount(cart.getTotalAmount())
	                .createdAt(cart.getCreateAt())
	                .updatedAt(cart.getUpdatedAt())
	                .build();
	    }

	    private CartItemResponseDTO mapToCartItemResponseDTO(CartItem cartItem) {

	        Product product = cartItem.getProduct();

	        return CartItemResponseDTO.builder()
	                .id(cartItem.getId())
	                .productId(product.getId())
	                .productName(product.getName())
	                .productImg(product.getImageUrl())
	                .productSku(product.getSku())
	                .unitPrice(product.getPrice())
	                .quantity(cartItem.getQuantity())
	                .subtotal(cartItem.getSubTotal())
	                .availableStock(product.getStockQuantity())
	                .addedAt(cartItem.getCreatedAt())
	                .build();
	    }

	    @Override
	    public CartResponseDTO getCartByUserId(Long userId) {
	        Cart cart = getCart(userId);
	        return mapToCartResponseDTO(cart);
	    }

	    @Override
	    public CartResponseDTO addItemToCart(Long userId, AddToCartRequestDTO dto) {

	        Cart cart = getCart(userId);
	        Product product = findProductById(dto.getProductId());

	        validateProductAvailability(product, dto.getQuantity());

	        Optional<CartItem> existing = cartItemRepository
	                .findByCartIdAndProductId(cart.getId(), product.getId());

	        if (existing.isPresent()) {

	            CartItem item = existing.get();

	            int newQty = item.getQuantity() + dto.getQuantity();
	            validateProductAvailability(product, newQty);

	            item.setQuantity(newQty);
	            item.calculateSubTotal();

	        } else {

	            CartItem item = CartItem.builder()
	                    .product(product)
	                    .quantity(dto.getQuantity())
	                    .unitPrice(product.getPrice())
	                    .build();

	            item.calculateSubTotal();
	            cart.addCartItem(item); // Cascade handles save
	        }

	        cart.recalculateTotal();

	        cartRepository.save(cart); // ⚠️ Not required, but kept

	        return mapToCartResponseDTO(cart);
	    }

	    @Override
	    public CartResponseDTO updateCartItem(Long userId, Long cartItemId, UpdateCartItemRequestDTO dto) {

	        Cart cart = getCart(userId);
	        CartItem cartItem = findCartItemById(cartItemId);

	        if (!cartItem.getCart().getId().equals(cart.getId())) {
	            throw new ResourceNotFoundException("CartItem", "id", cartItemId);
	        }

	        validateProductAvailability(cartItem.getProduct(), dto.getQuantity());

	        cartItem.setQuantity(dto.getQuantity());
	        cartItem.calculateSubTotal();

	        cart.recalculateTotal();

	        cartRepository.save(cart); // ⚠️ Not required, but kept

	        return mapToCartResponseDTO(cart);
	    }

	    @Override
	    public CartResponseDTO removeItemFromCart(Long userId, Long cartItemId) {

	        Cart cart = getCart(userId);
	        CartItem cartItem = findCartItemById(cartItemId);

	        if (!cartItem.getCart().getId().equals(cart.getId())) {
	            throw new ResourceNotFoundException("CartItem", "id", cartItemId);
	        }

	        cart.removeCartItem(cartItem); // orphanRemoval handles delete

	        cart.recalculateTotal();

	        cartRepository.save(cart); // ⚠️ Not required, but kept

	        return mapToCartResponseDTO(cart);
	    }

	    @Override
	    public CartResponseDTO clearCart(Long userId) {

	        Cart cart = getCart(userId);

	        cart.cleearCart(); // orphanRemoval deletes all items

	        cartRepository.save(cart); // ⚠️ Not required, but kept

	        return mapToCartResponseDTO(cart);
	    }

	    @Override
	    public CartItemResponseDTO getCartItem(Long userId, Long cartItemId) {

	        Cart cart = getCart(userId);
	        CartItem cartItem = findCartItemById(cartItemId);

	        if (!cartItem.getCart().getId().equals(cart.getId())) {
	            throw new ResourceNotFoundException("CartItem", "id", cartItemId);
	        }

	        return mapToCartItemResponseDTO(cartItem);
	    }

	    @Override
	    public boolean isProductInCart(Long userId, Long productId) {

	        Optional<Cart> cartOptional = cartRepository.findByUserId(userId);

	        if (!cartOptional.isPresent()) {
	            return false;
	        }

	        Cart cart = cartOptional.get();

	        return cartItemRepository.existsByCartIdAndProductId(cart.getId(), productId);
	    }

	    @Override
	    public CartResponseDTO incrementItemQuantity(Long userId, Long productId, int quantity) {

	        if (quantity <= 0) {
	            throw new IllegalArgumentException("Quantity must be greater than 0");
	        }

	        Cart cart = getCart(userId);

	        Optional<CartItem> optional = cartItemRepository
	                .findByCartIdAndProductId(cart.getId(), productId);

	        if (!optional.isPresent()) {
	            throw new ResourceNotFoundException("CartItem", "productId", productId);
	        }

	        CartItem cartItem = optional.get();

	        int newQty = cartItem.getQuantity() + quantity;

	        validateProductAvailability(cartItem.getProduct(), newQty);

	        cartItem.setQuantity(newQty);
	        cartItem.calculateSubTotal();

	        cart.recalculateTotal();

	        cartRepository.save(cart); // ⚠️ Not required, but kept

	        return mapToCartResponseDTO(cart);
	    }

	    @Override
	    public CartResponseDTO decrementItemQuantity(Long userId, Long productId, int quantity) {

	        if (quantity <= 0) {
	            throw new IllegalArgumentException("Quantity must be greater than 0");
	        }

	        Cart cart = getCart(userId);

	        Optional<CartItem> optional = cartItemRepository
	                .findByCartIdAndProductId(cart.getId(), productId);

	        if (!optional.isPresent()) {
	            throw new ResourceNotFoundException("CartItem", "productId", productId);
	        }

	        CartItem cartItem = optional.get();

	        int newQty = cartItem.getQuantity() - quantity;

	        if (newQty <= 0) {
	            cart.removeCartItem(cartItem); // orphanRemoval handles delete
	        } else {
	            cartItem.setQuantity(newQty);
	            cartItem.calculateSubTotal();
	        }

	        cart.recalculateTotal();

	        cartRepository.save(cart); // ⚠️ Not required, but kept

	        return mapToCartResponseDTO(cart);
	    }
	   
}
