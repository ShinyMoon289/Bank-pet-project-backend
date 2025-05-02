package com.example.kursachback2025.Controllers;


import com.example.kursachback2025.Models.PersonInfo;
import com.example.kursachback2025.Models.User;
import com.example.kursachback2025.Repositories.PersonInfoRepository;
import com.example.kursachback2025.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResourceAccessException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.MissingResourceException;

@RestController
@CrossOrigin(origins = "https://localhost:8000")
@RequestMapping("/")
public class UserController {

	@Autowired
	private UserRepository rep;

	@GetMapping("/users")
	public List<User> getAllUsers(){
		return rep.findAll();
	}

	@PostMapping("/users")
	public User createUser(@RequestBody User user){
		return rep.save(user);
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id){
		User user = rep.findById(id).orElseThrow(()-> new ResourceAccessException("User "+id+" was not found"));
		return ResponseEntity.ok(user);
	}

	@PutMapping("/users/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User newUser){

		User user = rep.findById(id)
				.orElseThrow(() -> new ResourceAccessException("User not exist with id :" + id));

		user.setLogin(newUser.getUsername());
		user.setInfo(newUser.getInfo());
		user.setPassword(newUser.getPassword());
		user.setRole(newUser.getRole());

		User updatedUser = rep.save(user);

		return ResponseEntity.ok(updatedUser);
	}

	@DeleteMapping("/users/{id}")
	public ResponseEntity<Map<String,Boolean>> deleteUser(@PathVariable Long id){
		User user = rep.findById(id)
				.orElseThrow(() -> new ResourceAccessException("Employee not exist with id :" + id));

		rep.delete(user);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
}
