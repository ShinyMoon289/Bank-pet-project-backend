package com.example.kursachback2025.Controllers;

import com.example.kursachback2025.Models.Deposit;
import com.example.kursachback2025.Repositories.DepositRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.ResourceAccessException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:8000")
@RequestMapping("/deposits")
public class DepositController {

	DepositController(DepositRepository depositRep){
		this.depositRep=depositRep;
	}
	DepositRepository depositRep;

	@GetMapping("/")
	public List<Deposit> getAllDeposits(){
		return depositRep.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Deposit> getDepositById(@PathVariable Long id){
		Deposit deposit = depositRep.findById(id).orElseThrow(()-> new ResourceAccessException("Deposit "+id+" was not found"));
		return ResponseEntity.ok(deposit);
	}

	@PostMapping("/")
	public Deposit createDeposit(@RequestBody Deposit deposit){
		return depositRep.save(deposit);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Deposit> updateDeposit(@PathVariable Long id, @RequestBody Deposit newDeposit){
		Deposit deposit = depositRep.findById(id)
				.orElseThrow(()->new ResourceAccessException("Deposit "+id+" was not found!"));
		deposit.setAccount(newDeposit.getAccount());
		deposit.setMoney(newDeposit.getMoney());
		deposit.setRequisits(newDeposit.getRequisits());
		deposit.setType(newDeposit.getType());

		Deposit updatedDeposit=depositRep.save(deposit);
		return ResponseEntity.ok(updatedDeposit);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String,Boolean>> deleteDeposit(@PathVariable Long id){

		Deposit deposit = depositRep.findById(id)
				.orElseThrow(() -> new ResourceAccessException("Deposit not exist with id :" + id));
		depositRep.delete(deposit);
		Map<String,Boolean> response = new HashMap<>();

		response.put("deleted",Boolean.TRUE);
		return ResponseEntity.ok(response);
	}


}
