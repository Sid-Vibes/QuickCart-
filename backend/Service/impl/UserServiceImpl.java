package e_commerce.Service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_commerce.DTOrequest.UpdateUserDTO;
import e_commerce.DTOrequest.UserRequestDTO;
import e_commerce.DTOresponse.UserResponseDTO;
import e_commerce.Entity.Cart;
import e_commerce.Entity.User;
import e_commerce.Exceptions.DuplicateResourceException;
import e_commerce.Exceptions.ResourceNotFoundException;
import e_commerce.Repository.UserRepository;
import e_commerce.Service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService{

	@Autowired
	private final UserRepository userRepo;
	
	@Override
	public UserResponseDTO createUser(UserRequestDTO userReqDTO) {
		// TODO Auto-generated method stub
		if (userRepo.existsByEmail(userReqDTO.getEmail())) {
            throw new DuplicateResourceException("User", "email", userReqDTO.getEmail());
        }
		User user = User.builder()
				    .fullname(userReqDTO.getFullname())
				    .address(userReqDTO.getAddress())
				    .email(userReqDTO.getEmail())
				    .password(userReqDTO.getPassword())
				    .phoneNo(userReqDTO.getPhoneNo())
				    .build();
		Cart cart = Cart.builder()
				    .user(user)
				    .build();
		user.setCart(cart);
		 User saveduser =userRepo.save(user);
		 return mapToResponseDTO(saveduser);
	}

	@Override
	public UserResponseDTO getUserById(Long id) {
		// TODO Auto-generated method stub
		Optional<User> user = userRepo.findById(id);
		if(user.isPresent()) {
			return mapToResponseDTO(user.get());
		}
		else {
			throw new ResourceNotFoundException("User","id",id);
		}
	}

	@Override
	public UserResponseDTO getUserByEmail(String email) {
		// TODO Auto-generated method stub
		Optional <User> user = userRepo.findByEmail(email);
		if(user.isPresent()) {
			 return mapToResponseDTO(user.get());
		}
		else {
			throw new ResourceNotFoundException("User","Email",email);
		}
	}

	@Override
	public List<UserResponseDTO> getAllUser() {
		// TODO Auto-generated method stub
		 List<User> users = userRepo.findAll();
	     List<UserResponseDTO> userdto = new ArrayList<>();
		 for(User user: users) {
			   userdto.add(mapToResponseDTO(user));
		 }
		 return userdto;
	}

	@Override
	public List<UserResponseDTO> getAllactiveUser() {
		// TODO Auto-generated method stub
	     List<User> users = userRepo.findByIsActiveTrue();
	     List<UserResponseDTO> userdto = new ArrayList<>();
		 for(User user: users) {
			   userdto.add(mapToResponseDTO(user));
		 }
		 return userdto;
	}

	@Override
	public UserResponseDTO updateUser(Long id, UpdateUserDTO dto) {
		// TODO Auto-generated method stub
	    User user = findUserbyId(id);
	    if (dto.getFullName() == null &&
	         dto.getPassword() == null &&
	         dto.getEmail() == null &&
	         dto.getPhone() == null &&
	         dto.getAddress() == null )
	    {
	    	throw new IllegalArgumentException("At least one field must be provided for update");
	    }
	    
	    if (dto.getFullName() != null) {
	        if (dto.getFullName().isBlank()) {
	            throw new IllegalArgumentException("Full name cannot be blank");
	        }
	        user.setFullname(dto.getFullName().trim());
	    }
	    
	    
	    if (dto.getPassword() != null) {
	        if (dto.getPassword().isBlank()) {
	            throw new IllegalArgumentException("Password cannot be blank");
	        }
	        user.setPassword(dto.getPassword()); 
	    }
	    
	    if (dto.getPhone() != null) {
	        if (dto.getPhone().isBlank()) {
	            throw new IllegalArgumentException("Phone cannot be blank");
	        }
	        user.setPhoneNo(dto.getPhone());
	    }
	    
	    
	    if (dto.getAddress() != null) {
	        if (dto.getAddress().isBlank()) {
	            throw new IllegalArgumentException("Address cannot be blank");
	        }
	        user.setAddress(dto.getAddress().trim());
	    }
	    
	    
	    if (dto.getEmail() != null) {
	        if (dto.getEmail().isBlank()) {
	            throw new IllegalArgumentException("Email cannot be blank");
	        }

	        String newEmail = dto.getEmail().trim();
            if (!newEmail.equals(user.getEmail()) &&
                userRepo.existsByEmail(newEmail)) {
                throw new DuplicateResourceException("User", "email", newEmail);
          }

             user.setEmail(newEmail);
	    }
	    
	    
	    User updatedUser = userRepo.save(user);
	    return mapToResponseDTO(updatedUser);
	}

	@Override
	public void ActivateUser(Long id) {
		// TODO Auto-generated method stub
		 User user = findUserbyId(id);
	     user.setIsActive(true);
	     userRepo.save(user);
		
	}

	@Override
	public void DeactivateUser(Long id) {
		
	     User user = findUserbyId(id);
	     user.setIsActive(false);
	     userRepo.save(user);
		
	}

	@Override
	public List<UserResponseDTO> searchUser(String keyword) {
		 List<User> users = userRepo.findByEmailOrName(keyword);
		 List<UserResponseDTO> userdto = new ArrayList<>();
		 for(User user: users) {
			   userdto.add(mapToResponseDTO(user));
		 }
		 return userdto;
	}

	@Override
	public boolean existsbyEmail(String email) {
		 return userRepo.existsByEmail(email);
	}
	
	private User findUserbyId(long id) {
		  Optional<User> userOpt= userRepo.findById(id);
		  if(userOpt.isPresent()) {
			  return userOpt.get();
		  }
		  else {
			  throw new ResourceNotFoundException("User","id",id);
		  }
	}
	
	private UserResponseDTO mapToResponseDTO(User user) {
		
		 return UserResponseDTO.builder()
				 .id(user.getId())
				 .fullName(user.getFullname())
				 .email(user.getEmail())
				 .phone(user.getPhoneNo())
				 .address(user.getAddress())
				 .isActive(user.getIsActive())
				 .build();
				 
	}

}
