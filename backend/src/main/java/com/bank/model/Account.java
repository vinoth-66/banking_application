package com.bank.model;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

public class Account {
	
	private static final AtomicLong COUNTER= new AtomicLong(10000000L);
	private String accountNumber;
	private String name;
	private String email;
	private BigDecimal balance;
	
	public Account(String name, String email,BigDecimal balance) {
		this.accountNumber = String.valueOf(COUNTER.getAndIncrement());
		this.name = name;
		this.email = email;
		this.balance = balance == null ? BigDecimal.ZERO : balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void credit(BigDecimal amount){
		this.balance = this.balance.add(amount);
	}
	
	public void debit(BigDecimal amount){
		this.balance = this.balance.subtract(amount);
	}
	
	
	public String toString(){
		return accountNumber+" "+name+" "+email+" "+balance;
	}
	
	

}
