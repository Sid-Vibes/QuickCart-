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
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl  implements CartService {
     
	 private CartRepository cartRepo;
	    private ProductRepository prodRepo;
	    private CartitemRepository cartItemRepo;
		public CartServiceImpl(CartRepository cartRepo, ProductRepository prodRepo, CartitemRepository cartItemRepo) {
			super();
			this.cartRepo = cartRepo;
			this.prodRepo = prodRepo;
			this.cartItemRepo = cartItemRepo;
		}
		private Cart getCart(Long userId) {
			Optional<Cart> opt=cartRepo.findByUserId(userId);
			if(opt.isEmpty()) {
				throw new ResourceNotFoundException("Cart","userId",userId);
			}
			return opt.get();
		}
		private Product findProductById(Long prodId) {
			Optional<Product> opt=prodRepo.findById(prodId);
			if(opt.isEmpty()) {
				throw new ResourceNotFoundException("Product","prodId",prodId);
			}
			return opt.get();
		}
		private CartItem findCartItemById(Long cartItemId) {
			Optional<CartItem> opt=cartItemRepo.findById(cartItemId);
			if(opt.isEmpty()) {
				throw new ResourceNotFoundException("CartItem","cartItemId",cartItemId);
			}
			return opt.get();
		}
		private void validateProductAvailability(Product product,int requestQty) {
			if(!product.getAvailable()) {
				throw new InsufficientStockException(product.getName()+" is not available");
			}
			if(product.getStockQuantity()<requestQty) {
				throw new InsufficientStockException("Insufficient stock for "+
			product.getName()+
			". Available:"+product.getStockQuantity()+
			",Requested:"+requestQty);
			}
		}
		private CartResponseDTO mapToCartResponseDTO(Cart cart) {
			List<CartItemResponseDTO>items=new ArrayList<>();
			for(CartItem item:cart.getCartItems()) {
				items.add(mapToCartItemResponseDTO(item));
			}
			return  CartResponseDTO.builder()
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
		private CartItemResponseDTO mapToCartItemResponseDTO(CartItem item) {
			Product product=item.getProduct();
			return CartItemResponseDTO.builder()
					.id(item.getId())
					.productId(product.getId())
					.productName(product.getName())
					.productImg(product.getImageUrl())
					.productSku(product.getSku())
					.unitPrice(product.getPrice())
					.quantity(item.getQuantity())
					.subtotal(item.getSubTotal())
					.availableStock(product.getStockQuantity())
					.addedAt(item.getCreatedAt())
					.build();
		}
	
	
	
	
	@Override
	public CartResponseDTO getCartByUserId(Long userId) {
		// TODO Auto-generated method stub
	      Cart cart = getCart(userId);
		return mapToCartResponseDTO(cart);
	}

	@Override
	public CartResponseDTO addItemToCart(Long userId, AddToCartRequestDTO dto) {
		// TODO Auto-generated method stub
    	Cart cart=getCart(userId);
		
		//Fetch the product
	    Product product=findProductById(dto.getProductId());
	    
	    //Validate the qty
	    validateProductAvailability(product, dto.getQuantity());
	    Optional<CartItem>opt=cartItemRepo.findByCartIdAndProductId(cart.getId(),product.getId());
		if(opt.isPresent()) {
			CartItem cartItem=opt.get();
			int newQty=cartItem.getQuantity()+dto.getQuantity();
			validateProductAvailability(product, newQty);
			cartItem.setQuantity(newQty);
			cartItem.calculateSubTotal();
			cartItemRepo.save(cartItem);
	    	}else {
			CartItem cartItem=CartItem.builder()
							  .product(product)
							  .quantity(dto.getQuantity())
							  .unitPrice(product.getPrice())
							  .build();
		    cartItem.calculateSubTotal();
			cart.addCartItem(cartItem);
		}
	     cartRepo.save(cart);
	 	return mapToCartResponseDTO(cart);
	}
	

	@Override
	public CartResponseDTO updateCartItem(Long userId, Long cartITemId, UpdateCartItemRequestDTO dto) {
		// TODO Auto-generated method stub
		Cart cart=getCart(userId);
		CartItem cartItem=findCartItemById(cartITemId);
		if(!cartItem.getCart().getId().equals(cart.getId())) {
	       throw new ResourceNotFoundException("CartItem","id",cartItem);
		}
		validateProductAvailability(cartItem.getProduct(), dto.getQuantity());
		cartItem.setQuantity(dto.getQuantity());
		cartItem.calculateSubTotal();
		cart.recalculateTotal();
		cartRepo.save(cart);
		return mapToCartResponseDTO(cart);
	}

	@Override
	public CartResponseDTO removeItemFromCart(Long userId, Long cartItemId) {
		// TODO Auto-generated method stub
		Cart cart = getCart(userId);
		CartItem cartItem=findCartItemById(cartItemId);
		if(!cartItem.getCart().getId().equals(cart.getId())) {
	       throw new ResourceNotFoundException("CartItem","id",cartItem);
		}
		cart.removeCartItem(cartItem);
		cart.recalculateTotal();
		cartRepo.save(cart);
		return mapToCartResponseDTO(cart);
	}

	@Override
	public CartResponseDTO clearCart(Long userId) {
		// TODO Auto-generated method stub
		Cart cart = getCart(userId);
		cart.cleearCart();
		cartRepo.save(cart);
		return mapToCartResponseDTO(cart);
	}

	@Override
	public CartItemResponseDTO getCartItem(Long userId, Long cartItemId) {
		// TODO Auto-generated method stub
		Cart cart = getCart(userId);
		CartItem cartItem=findCartItemById(cartItemId);
		if(!cartItem.getCart().getId().equals(cart.getId())) {
	       throw new ResourceNotFoundException("CartItem","id",cartItem);
		}
		
		return mapToCartItemResponseDTO(cartItem);
	}

	@Override
	public boolean isProductInCart(Long userId, Long productId) {
		// TODO Auto-generated method stub
		Optional<Cart> opt = cartRepo.findByUserId(userId);
		if(!opt.isPresent()) {
			return false;
		}
		 Cart cart = opt.get();
		return cartItemRepo.existsByCartIdAndProductId(cart.getId(),productId);
	}

	@Override
	public CartResponseDTO incrementItemQuantity(Long userId, Long productId, int quantity) {
		// TODO Auto-generated method stub
		if(quantity<=0) {
			throw  new IllegalArgumentException("Quanitity is must be positive");
		}
		Cart cart = getCart(userId);
		Optional<CartItem>opt = cartItemRepo.findByCartIdAndProductId(userId, productId);
		if(!opt.isPresent()) {
			throw new ResourceNotFoundException("CartItem","prodouctId", productId);
		}
		CartItem cartitem = opt.get();
		int newQty=cartitem.getQuantity()+quantity;
		validateProductAvailability(cartitem.getProduct(), newQty);
        cartitem.setQuantity(newQty);
        cartitem.calculateSubTotal();
        cart.recalculateTotal();
        cartRepo.save(cart);
		
		return  mapToCartResponseDTO(cart);
		
	}

	@Override
	public CartResponseDTO decrementItemQuantity(Long userId, Long productId, int quantity) {
		// TODO Auto-generated method stub
		if(quantity<=0) {
			throw  new IllegalArgumentException("Quanitity is must be negative");
		}
		Cart cart = getCart(userId);
		Optional<CartItem>opt = cartItemRepo.findByCartIdAndProductId(userId, productId);
		if(!opt.isPresent()) {
			throw new ResourceNotFoundException("CartItem","prodouctId", productId);
		}
		CartItem cartitem = opt.get();
		int newQty=cartitem.getQuantity()-quantity;
		if(newQty<=0) {
			cart.removeCartItem(cartitem);
		}
		else {
			cartitem.setQuantity(newQty);
	        cartitem.calculateSubTotal();
		}
        cart.recalculateTotal();
        cartRepo.save(cart);
		
		return  mapToCartResponseDTO(cart);
	}
  
}
