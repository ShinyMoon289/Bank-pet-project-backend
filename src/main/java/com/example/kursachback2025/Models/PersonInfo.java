package com.example.kursachback2025.Models;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

@Table(name="personinfo")
@Entity
public class PersonInfo implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;
	@Column(name = "firstname",nullable = false)
	private String firstName;
	@Column(name="lastname",nullable = false)
	private String lastName;
	@Column(name = "middlename",nullable = false)
	private String middleName;
	@Column(name = "telephone",nullable = false,unique = true)
	private int telephone;
	@Column(name="birthdate",nullable = false)
	private LocalDate birthdate;

	public String getPassport() {
		return passport;
	}

	public void setPassport(String passport) {
		this.passport = passport;
	}

	@Column(name="passport",nullable = false,unique = true)
	private String passport;

	@Column(name = "email",unique = true,nullable = false)
	private String email;


	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}


	public String getEmail(){
		return this.email;
	}
	public void setEmail(String mail){
		this.email=mail;
	}

	public String getFirstName(){
		return this.firstName;
	}
	public void setFirstName(String name){
		this.firstName=name;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public String getMiddleName() {
		return this.middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public int getTelephone() {
		return this.telephone;
	}

	public void setTelephone(int telephone) {
		this.telephone = telephone;
	}

	public LocalDate getBirthdate() {
		return this.birthdate;
	}

	public void setBirthdate(LocalDate birthdate) {
		this.birthdate = birthdate;
	}
}
