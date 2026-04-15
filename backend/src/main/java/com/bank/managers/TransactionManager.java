package com.bank.managers;

import java.math.BigDecimal;

import com.bank.exceptions.AccountNotFoundException;
import com.bank.exceptions.InsufficientBalanceException;
import com.bank.exceptions.InvalidAmountException;
import com.bank.model.Account;
import com.bank.database.TransactionDB;
import com.bank.helpers.FileReportUtil;

public class TransactionManager {
	
	private final AccountManager AccountManager;
	private final TransactionDB txRepo;
	private final AlertManager AlertManager;
	
	
	public TransactionManager(AccountManager AccountManager,TransactionDB txRepo,AlertManager AlertManager) {
		this.AccountManager = AccountManager;
		this.txRepo = txRepo;
		this.AlertManager = AlertManager;
	}
	
	// Method to process money deposit
	public void deposit(String accNo, BigDecimal amount) throws AccountNotFoundException, 
	InvalidAmountException
	{
		
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be positive..!");
		}
		
		
		Account account = AccountManager.getAccount(accNo);
		account.credit(amount);
		txRepo.logTransaction("DEPOSIT", accNo, amount.doubleValue(), null);
		FileReportUtil.writeLine("DEPOSIT | Acc: "+accNo+" | Amount: "+amount);
		AlertManager.checkBalance(account);
		
		System.out.println("Deposited : "+amount+" to "+accNo);
		
	}
	
	public void withdraw(String accNo, BigDecimal amount) throws AccountNotFoundException, 
	InvalidAmountException, InsufficientBalanceException
	{
		
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be positive..!");
		}
		
		
		Account account = AccountManager.getAccount(accNo);
		if(account.getBalance().compareTo(amount) < 0) {
			throw new InsufficientBalanceException("Insufficient Balance..!");
		}
		
		account.debit(amount);
		txRepo.logTransaction("WITHDRAW", accNo, amount.doubleValue(), null);
		FileReportUtil.writeLine("WITHDRAW | Acc: "+accNo+" | Amount: "+amount);
		
		AlertManager.checkBalance(account);
		
		System.out.println("Withdraw : "+amount+" to "+accNo);
		
	}
	
	public void transfer(String fromAcc, String toAcc,BigDecimal amount) throws InvalidAmountException, AccountNotFoundException, InsufficientBalanceException{
		
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new InvalidAmountException("Amount must be positive..!");
		}
		
		Account sender = AccountManager.getAccount(fromAcc);
		Account receiver = AccountManager.getAccount(toAcc);
		
		if(sender.getBalance().compareTo(amount) < 0) {
			throw new InsufficientBalanceException("Insufficient Balance..!");
		}
		
		sender.debit(amount);
		AlertManager.checkBalance(sender);
		receiver.credit(amount);
		AlertManager.checkBalance(receiver);
		
		txRepo.logTransaction("TRANSFER", fromAcc, amount.doubleValue(), toAcc);
		FileReportUtil.writeLine("TRANSFER | Acc: "+fromAcc+" | Amount: "+amount+" | to "+toAcc);
		System.out.println(amount +" Transfer Successfull from : "+fromAcc+" to "+toAcc);
	}
	
	

}





