package e_commerce.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import e_commerce.Entity.User;

public interface UserRepository extends JpaRepository<User,Long>{
	
	Optional<User>findByEmail(String email);
    
	boolean existsByEmail(String email);
	
	List<User> findByIsActiveTrue();
	
	@Query("SELECT u FROM User u WHERE LOWER(u.fullname) LIKE LOWER(CONCAT('%',:keyword ,'%'))"
			+ "OR LOWER(u.email) LIKE LOWER(CONCAT('%',:keyword,'%'))")
	List<User>findByEmailOrName(@Param("keyword") String keyword);
}
