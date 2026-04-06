package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long accountId; 

	private String type;
	private double amount;
	private LocalDateTime time;

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}

	public Long getAccountId() { 
		return accountId;
	}
	public void setAccountId(Long accountId) { 
		this.accountId = accountId; 
	}

	public String getType() { 
		return type; 
	}
	public void setType(String type) { 
		this.type = type; 
	}

	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDateTime getTime() { 
		return time; 
	}
	public void setTime(LocalDateTime time) { 
		this.time = time; 
	}
}