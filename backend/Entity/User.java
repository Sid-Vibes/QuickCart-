package e_commerce.Entity;

import java.util.ArrayList;

import java.util.List;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
	@Column(nullable=false,length=50)
    private String fullname;
	@Column(nullable=false,length=50)
    private String email;
	@Column(nullable=false,length=40)
    private String password;
	@Column(nullable=false,length=15)
    private String phoneNo;
	@Column(nullable=false,length=50)
    private String address;
	@Builder.Default
    private Boolean isActive = true;
	@OneToOne(mappedBy="user",cascade=CascadeType.ALL,orphanRemoval=true)
	private Cart cart;
	@OneToMany(mappedBy="user",cascade=CascadeType.ALL,orphanRemoval=true)
	@Builder.Default
	private List<Order>order = new ArrayList<>();
	
	
    
    
    
}
