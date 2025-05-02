package com.example.kursachback2025.Models;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "interestrate")
public class InterestRate implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;


	@Column(name = "rate",nullable = false)
	private double rate;

	@Column(name = "fixed",nullable = false)
	private boolean fixed;

	@Column(name = "endmonth",nullable = false)
	private boolean endmonth;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public boolean isFixed() {
		return fixed;
	}

	public void setFixed(boolean fixed) {
		this.fixed = fixed;
	}

	public boolean isEndmonth() {
		return endmonth;
	}

	public void setEndmonth(boolean endmonth) {
		this.endmonth = endmonth;
	}
}
