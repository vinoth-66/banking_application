package com.bank.managers;

import java.math.BigDecimal;

import com.bank.model.Account;
import com.bank.helpers.EmailUtil;

public class AlertManager {
	
	private final BigDecimal threshold;
	
	public AlertManager(BigDecimal threshold) {
		this.threshold = threshold;
	}
	
	public void checkBalance(Account account){
		if(account.getBalance().compareTo(threshold) <= 0) {
			String subject = "Low Balance Alert: "+account.getAccountNumber();
			String message = "Dear "+account.getName()+", \n\n Your Account Balance is Low: "+account.getBalance()+
					"\nPlease maintain the minimum balance.";
			EmailUtil.sendEmail(account.getEmail(),subject,message);
		}
		
	}
}
