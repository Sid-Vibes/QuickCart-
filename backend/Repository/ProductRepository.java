package e_commerce.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import e_commerce.Entity.Product;
import jakarta.transaction.Transactional;

public interface ProductRepository extends JpaRepository<Product , Long>{
    
	public Optional<Product> findBySku(String sku);
	
	public Boolean existsBysku(String sku);
	
	List<Product> findByAvailableTrue();
	
	public List<Product> findByCategoryIgnoreCase(String category);
	
	public List<Product>findByPriceBetween(double minPrice, double maxPrice);
	
	@Query("SELECT p FROM Product p WHERE (LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
		       "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) "
		       + "AND p.available=true")
		Page<Product> searchProducts(@Param("keyword") String keyword,Pageable page);
	
	
	@Modifying
	@Transactional
	@Query("UPDATE Product p SET p.stockQuantity=p.stockQuantity - :quantity "+
	"WHERE p.id=:productId AND p.stockQuantity >= :quantity")
	public int decreaseStock(@Param("productId") Long productId,@Param("quantity") Integer quantity);
	
	@Modifying
	@Transactional
	@Query("UPDATE Product p SET p.stockQuantity = p.stockQuantity + :quantity "
			+ "WHERE p.id = :productId AND :quantity > 0")
	public int increaseStock(@Param("productId") Long productId,@Param("quantity") Integer quantity);
	
	@Query("SELECT p FROM Product p WHERE p.stockQuantity<:threshold")
	public List<Product>findLowStockProducts(@Param("threshold") Integer threshold);
}




