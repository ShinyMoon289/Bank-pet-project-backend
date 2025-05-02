package com.example.kursachback2025.Controllers;

import com.example.kursachback2025.Models.PersonInfo;
import com.example.kursachback2025.Repositories.PersonInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://localhost:8000")
@RequestMapping("/")
public class PersonInfoController {
	@Autowired
	private PersonInfoRepository personRep;

	@GetMapping("/infos")
	public List<PersonInfo>getAllInfos(){return personRep.findAll();}

	@PostMapping("/infos")
	public PersonInfo createInfo(@RequestBody PersonInfo info){return personRep.save(info);}


}
