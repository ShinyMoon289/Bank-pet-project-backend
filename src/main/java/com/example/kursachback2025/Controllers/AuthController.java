package com.example.kursachback2025.Controllers;


import com.example.kursachback2025.Models.Account;
import com.example.kursachback2025.Models.User;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private  JWTUtils jwtUtils;

	@Autowired
	private JwtAccountDetailsService accountService;
	@Autowired
	private  AuthenticationManager authManager;

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest)throws Exception{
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


}
