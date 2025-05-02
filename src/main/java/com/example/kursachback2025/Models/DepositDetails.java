package com.example.kursachback2025.Models;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "depositdetails")
public class DepositDetails implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;

	@Column(name = "duration",nullable = false)
	private int duration;

	@Column(name = "currency",nullable = false)
	private String currency;

	@Column(name = "capitalizing",nullable = false)
	private boolean capitalizing;

	@Column(name="insured",nullable = false)
	private boolean insurance;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "rate_id",referencedColumnName = "id",nullable = false)
	private InterestRate rate;


	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public boolean isCapitalizing() {
		return capitalizing;
	}

	public void setCapitalizing(boolean capitalizing) {
		this.capitalizing = capitalizing;
	}

	public boolean isInsurance() {
		return insurance;
	}

	public void setInsurance(boolean insurance) {
		this.insurance = insurance;
	}

	public InterestRate getRate() {
		return rate;
	}

	public void setRate(InterestRate rate) {
		this.rate = rate;
	}
}
