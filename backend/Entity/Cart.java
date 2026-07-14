package e_commerce.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cart {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private Long id;
     @OneToOne(fetch=FetchType.LAZY)
     @JoinColumn(name="user_id",nullable=false,unique=true)
	 private User user;
     @OneToMany(mappedBy="cart",cascade=CascadeType.ALL,orphanRemoval=true)
     @Builder.Default
	 private List<CartItem>cartItems = new ArrayList<>();
     @Builder.Default
     @Column
	 private Integer totalItems=0;
     @Builder.Default
     @Column(nullable=false)
	 private double totalAmount=0.0;
     @CreationTimestamp
     @Column(updatable=false)
	 private LocalDateTime createAt;
     @UpdateTimestamp
	 private LocalDateTime updatedAt;
     
     // helper Method 
     
     public void recalculateTotal() {
    	 double x = 0;
    	 int count =0;
    	 for(CartItem cart : cartItems) {
    		 x=x+cart.getSubTotal();
    		 count=count+cart.getQuantity();
    	 }
    	 this.totalItems=count;
    	 this.totalAmount=x;
    	 
     }
     
     public void addCartItem(CartItem item) {
    	 cartItems.add(item);
    	 item.setCart(this);
         recalculateTotal();
     }
     public void removeCartItem(CartItem item) {
    	 cartItems.remove(item);
    	 item.setCart(null);
    	 recalculateTotal();
     }
     
     public void cleearCart() {
    	 for(CartItem item: new ArrayList<>(cartItems)) {
    		  item.setCart(null);   		 
    	 }
    	 cartItems.clear();
    	 this.totalAmount=0.0;
    	 this.totalItems=0;
     }
}
