package e_commerce.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import e_commerce.DTOrequest.UpdateUserDTO;
import e_commerce.DTOrequest.UserRequestDTO;
import e_commerce.DTOresponse.ApiResponseDTO;
import e_commerce.DTOresponse.UserResponseDTO;
import e_commerce.Service.impl.UserServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserController {
   
	@Autowired
	private  final UserServiceImpl srv;
	
	@PostMapping
	public ResponseEntity<ApiResponseDTO<UserResponseDTO>> createUser(@Valid @RequestBody UserRequestDTO userdto){
		
		UserResponseDTO createdUser = srv.createUser(userdto);
	    
		  return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body(ApiResponseDTO.Success("User created successfully", createdUser));
		
	}
	
	@GetMapping("/{id}")
      public ResponseEntity<ApiResponseDTO<UserResponseDTO>> geUserbyId(@PathVariable Long id){
		UserResponseDTO User = srv.getUserById(id);
		  return ResponseEntity.ok(ApiResponseDTO.Success(User));
		
	}
	@GetMapping("/email/{email}")
    public ResponseEntity<ApiResponseDTO<UserResponseDTO>> geUserbyEmail(@PathVariable String email){
		UserResponseDTO User = srv.getUserByEmail(email);
		  return ResponseEntity.ok(ApiResponseDTO.Success(User));
		
	}
	
	@GetMapping
	public ResponseEntity<ApiResponseDTO<List<UserResponseDTO>>>getallUser(){
		
		List<UserResponseDTO> userList = srv.getAllUser();
		
		return ResponseEntity.ok(ApiResponseDTO.Success("Fetched" + userList +"Users"));
	}
	
	@GetMapping("/active")
	public ResponseEntity<ApiResponseDTO<List<UserResponseDTO>>>getallActiveUser(){
		
		List<UserResponseDTO> userList = srv.getAllactiveUser();
		
		return ResponseEntity.ok(ApiResponseDTO.Success(userList));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponseDTO<UserResponseDTO>>updateUser(@PathVariable Long id, UpdateUserDTO dto){
		 UserResponseDTO   User = srv.updateUser(id, dto);
		 return ResponseEntity.ok(ApiResponseDTO.Success("User updated...", User));
	}
	
	@PatchMapping("/{id}/activate")
	public ResponseEntity<ApiResponseDTO<Void>>UserActivite(@PathVariable Long id)
	{
		 srv.ActivateUser(id);
		 return ResponseEntity.ok(ApiResponseDTO.Success("User is Activated..."));
	}
	
	@PatchMapping("/{id}/deactivate")
	public ResponseEntity<ApiResponseDTO<Void>>UserDeactivite(@PathVariable Long id)
	{
		 srv.DeactivateUser(id);
		 return ResponseEntity.ok(ApiResponseDTO.Success("User is De-Activated..."));
	}
	
	@GetMapping("/search")
	public ResponseEntity<ApiResponseDTO<List<UserResponseDTO>>>serachUser(@RequestParam String keyword){
		
		List<UserResponseDTO> userDto =   srv.searchUser(keyword);
		
		return ResponseEntity.ok(ApiResponseDTO.Success(userDto));
	}
	@GetMapping("/check-email")
	public ResponseEntity<ApiResponseDTO<Boolean>>checkEmail(@RequestParam String keyword){
		
		 Boolean user =  srv.existsbyEmail(keyword);
		 
		 return ResponseEntity.ok(ApiResponseDTO.Success(user ? "Exists the User": "Ready to use email"));
	}

	
	
}
