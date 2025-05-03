package com.example.kursachback2025.Controllers;


import com.example.kursachback2025.Models.Account;
import com.example.kursachback2025.Models.User;
import com.example.kursachback2025.Repositories.AccountRepository;
import com.example.kursachback2025.Utils.JWTUtils;
import com.example.kursachback2025.Utils.JwtAccountDetailsService;
import com.example.kursachback2025.Utils.UtilClasses.AuthRequest;
import com.example.kursachback2025.Utils.UtilClasses.AuthResponse;
import com.example.kursachback2025.Utils.UtilClasses.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResourceAccessException;

@CrossOrigin(origins = "http://localhost:8000")
@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private  JWTUtils jwtUtils;

	@Autowired
	private JwtAccountDetailsService accountService;

	@Autowired
	private AccountRepository accRep;
	@Autowired
	private  AuthenticationManager authManager;

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest)throws Exception{
		System.out.println(authRequest);
		Authentication auth = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						authRequest.login(),
						authRequest.password()
				)
		);

		var user = (User) auth.getPrincipal();
		var jwtToken = jwtUtils.generateToken(user);
		return ResponseEntity.ok(new AuthResponse(jwtToken));
	}

	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {


		Account account = accountService.createAccount(request);
		String jwtToken = jwtUtils.generateToken(account.getUser());
		return ResponseEntity.ok(new AuthResponse(jwtToken));
	}

	@GetMapping("/me")
	//Цыганский трюк с отсылкой ответного токена в качестве аргумента
	public ResponseEntity<Account> getMe(@RequestHeader("Authorization") String token){
		String username =jwtUtils.extractUsername(token);
		User user = (User)accountService.loadUserByUsername(username);
		Account account=  accRep.findByUser(user).orElseThrow( ()->new ResourceAccessException("Account was not found!"));
		return ResponseEntity.ok(account);
	}


}
