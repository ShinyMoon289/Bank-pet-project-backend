package com.example.kursachback2025.Utils;

import com.example.kursachback2025.Models.Account;
import com.example.kursachback2025.Models.User;
import com.example.kursachback2025.Repositories.AccountRepository;
import com.example.kursachback2025.Repositories.UserRepository;
import com.example.kursachback2025.Utils.UtilClasses.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
@RequiredArgsConstructor
public class JwtAccountDetailsService implements UserDetailsService {

	private final AccountRepository accountRep;
	private final UserRepository userRep;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userRep.findByLogin(username).orElseThrow(()-> new UsernameNotFoundException("User was not found"));

	}

	public Account createAccount(RegisterRequest request){
		Account account= Account.builder()
				.user(request.user())
				.registered(LocalDate.now())
				.build();
		return accountRep.save(account);
	}


}
