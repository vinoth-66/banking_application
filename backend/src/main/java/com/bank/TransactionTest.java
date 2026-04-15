package com.bank;

import java.math.BigDecimal;

import com.bank.exceptions.AccountNotFoundException;
import com.bank.exceptions.InsufficientBalanceException;
import com.bank.exceptions.InvalidAmountException;
import com.bank.model.Account;
import com.bank.database.AccountDB;
import com.bank.database.TransactionDB;
import com.bank.managers.AccountManager;
import com.bank.managers.AlertManager;
import com.bank.managers.TransactionManager;

public class TransactionTest {

	public static void main(String[] args) {
		
		AccountDB accRepo = new AccountDB();
		TransactionDB trxRepo = new TransactionDB();
		
		AccountManager AccountManager = new AccountManager(accRepo);
		AlertManager AlertManager = new AlertManager(new BigDecimal("1000"));
		TransactionManager trxService = new TransactionManager(AccountManager,trxRepo,AlertManager);
		
		try {
			
			Account account1 = AccountManager.createAccount("Krish", "chinnikrishna82277@gmail.com", new BigDecimal("5000"));
			Account account2 = AccountManager.createAccount("Madhu", "madhu@gmail.com", new BigDecimal("2000"));
			//trxService.deposit(account1.getAccountNumber(), new BigDecimal("500"));
			//trxService.withdraw(account1.getAccountNumber(), new BigDecimal("4500"));
			
			trxService.transfer(account1.getAccountNumber(), account2.getAccountNumber(), new BigDecimal("4500"));
			
			System.out.println(account1.getBalance());//4000
			System.out.println(account2.getBalance());//3000
			
		} catch (InvalidAmountException | AccountNotFoundException | InsufficientBalanceException  e) {
			 
			e.printStackTrace();
		}
		
		
	}

}
