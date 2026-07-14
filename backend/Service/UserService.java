package e_commerce.Service;

import java.util.List;

import e_commerce.DTOrequest.UpdateUserDTO;
import e_commerce.DTOrequest.UserRequestDTO;
import e_commerce.DTOresponse.UserResponseDTO;

public interface UserService {
  
	public  UserResponseDTO createUser(UserRequestDTO userReqDTO);
	
	public  UserResponseDTO getUserById(Long id);
	
	public  UserResponseDTO getUserByEmail(String email);
	
	public  List<UserResponseDTO>getAllUser();
	
	public List<UserResponseDTO>getAllactiveUser();
	
	public UserResponseDTO updateUser(Long id, UpdateUserDTO userReqDTO);
	
	public void ActivateUser(Long id);
	
	public void DeactivateUser(Long id);
	
	List<UserResponseDTO>searchUser(String keyword);
	
	 boolean existsbyEmail(String email);
	
}
