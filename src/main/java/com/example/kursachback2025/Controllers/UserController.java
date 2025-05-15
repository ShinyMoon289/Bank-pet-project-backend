package com.example.kursachback2025.Controllers;


import com.example.kursachback2025.Models.User;
import com.example.kursachback2025.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResourceAccessException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:8000")
@RestController
@RequestMapping("/users")
public class UserController {

	private final UserRepository userRep;

	public UserController(UserRepository userRep){
		this.userRep=userRep;
	}

	@GetMapping("/")
	public List<User> getAllUsers(){
		return userRep.findAll();
	}

	@PostMapping("/")
	public User createUser(@RequestBody User user){
		return userRep.save(user);
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id){
		User user = userRep.findById(id).orElseThrow(()-> new ResourceAccessException("User "+id+" was not found"));
		return ResponseEntity.ok(user);
	}

	@GetMapping("/login/{login}")
	public ResponseEntity<User> getUserByLogin(@PathVariable String login, @RequestHeader("Authorization") String token){
		User user= userRep.findByLogin(login).orElseThrow(()-> new ResourceAccessException("user "+ login +" was not found"));
		return ResponseEntity.ok(user);
	}


	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User newUser){

		User user = userRep.findById(id)
				.orElseThrow(() -> new ResourceAccessException("User not exist with id :" + id));

		user.setLogin(newUser.getUsername());
		user.setInfo(newUser.getInfo());
		user.setPassword(newUser.getPassword());
		user.setRole(newUser.getRole());

		User updatedUser = userRep.save(user);

		return ResponseEntity.ok(updatedUser);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String,Boolean>> deleteUser(@PathVariable Long id){
		User user = userRep.findById(id)
				.orElseThrow(() -> new ResourceAccessException("Employee not exist with id :" + id));

		userRep.delete(user);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
}
