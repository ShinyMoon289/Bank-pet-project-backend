package com.example.kursachback2025.Controllers;


import com.example.kursachback2025.Models.Account;
import com.example.kursachback2025.Repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResourceAccessException;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins ="http://localhost:8000")
@RequestMapping("/")
public class AccountController {

	@Autowired
	private AccountRepository accountRep;

	@GetMapping("/accounts")
	public List<Account> getAllAccounts(){return accountRep.findAll();}

	@PostMapping("/accounts")
	public Account createAccount(@RequestBody Account account){
		account.setRegistered(LocalDate.now());
		return accountRep.save(account);
	}

	@GetMapping("/accounts/{id}")
	public ResponseEntity<Account> getAccountById(@PathVariable Long id){
		Account account = accountRep.findById(id).orElseThrow(()-> new ResourceAccessException("Account "+id+" was not found"));
		return ResponseEntity.ok(account);
	}

	@PutMapping("/accounts/{id}")
	public ResponseEntity<Account> updateAccount(@PathVariable Long id, @RequestBody Account newAccount){
		Account account = accountRep.findById(id)
				.orElseThrow(()-> new ResourceAccessException("Account not exist with id :" + id));
		account.setUser(newAccount.getUser());
		Account savedAccount = accountRep.save(account);

		return ResponseEntity.ok(savedAccount);
	}

	@DeleteMapping("/accounts/{id}")
	public ResponseEntity<Map<String,Boolean>> deleteAccount(@PathVariable Long id){
		Account account = accountRep.findById(id)
				.orElseThrow(()-> new ResourceAccessException("Account not exist with id :" + id));

		accountRep.delete(account);
		Map<String,Boolean> response = new HashMap<>();
		response.put("deleted",Boolean.TRUE);
		return ResponseEntity.ok(response);
	}



}
