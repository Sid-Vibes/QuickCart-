package e_commerce.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import e_commerce.Entity.Cart;

public interface CartRepository extends JpaRepository<Cart,Long>{
    
	 Optional<Cart>findByUserId(Long UserId);
	 
	 boolean existsByUserId(Long UserId);
	 
	 void deleteByUserId(Long UserId);
	 
	 
	 @Query("SELECT c FROM Cart c " 
	 		+ "LEFT JOIN FETCH c.cartItems ci "
	 		+   "LEFT JOIN FETCH ci.product "
	 		+     "WHERE c.user.id = :userId")
	 Optional<Cart>findByUserIdwithitems(@Param("UserId") Long UserId);
}
