package e_commerce.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import e_commerce.Entity.Order;

public interface OrderRepository extends JpaRepository<Order,Long>{
	
	List<Order> findByUserIdOrderByOrderDateDesc(Long userId);
	
	public Page<Order>findByUserId(Long UserId,Pageable page);
	
	public List<Order>findByStatus(String status);
	
	// find order with items
	@Query("SELECT o FROM Order o "
			+ "LEFT JOIN FETCH o.orderItems oi "
			+ "LEFT JOIN FETCH oi.product "
			+ "WHERE o.id =:orderId")
	public Optional<Order>findByIdWithItems(@Param("orderId") Long orderId);
	
	// find order with items 
	@Query("SELECT o FROM Order o "
			+ "LEFT JOIN FETCH o.orderItems oi "
			+ "LEFT JOIN FETCH oi.product "
			+ "WHERE o.orderNumber =:orderNumber")
	public Optional<Order>findByOrderNumberWithItems(@Param("orderNumber") String orderNumber);
	
  // order
	 @Query("SELECT o FROM Order o "
			+" WHERE o.orderNumber LIKE %:Keyword% "
	 		+ "OR o.user.fullname LIKE %:Keyword% "
	 		+ "OR o.user.email LIKE %:Keyword%")
	Page<Order> serachOrders(@Param("Keyword") String Keyword, Pageable pageable);
}
