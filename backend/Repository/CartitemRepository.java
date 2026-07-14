package e_commerce.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import e_commerce.Entity.CartItem;

public interface CartitemRepository extends JpaRepository<CartItem,Long>{

	 public Optional<CartItem>findByCartIdAndProductId(Long cartId,Long productId);
	 
	 public boolean existsByCartIdAndProductId(Long cartId, Long productId);
	 
}


