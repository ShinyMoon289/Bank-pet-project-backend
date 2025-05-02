package com.example.kursachback2025.Models;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "deposit")
public class Deposit implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;

	@Column(name = "money_sum",nullable = false)
	private double money;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "accountid",referencedColumnName = "id",nullable = false)
	private Account account;

	@Column(name = "requisits",unique = true,nullable = false)
	private String requisits;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "typeid",referencedColumnName = "id",nullable = false)
	private DepositDetails type;


	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public double getMoney() {
		return money;
	}

	public void setMoney(double money) {
		this.money = money;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public String getRequisits() {
		return requisits;
	}

	public void setRequisits(String requisits) {
		this.requisits = requisits;
	}

	public DepositDetails getType() {
		return type;
	}

	public void setType(DepositDetails type) {
		this.type = type;
	}
}
