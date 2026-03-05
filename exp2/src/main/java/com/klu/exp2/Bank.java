package com.klu.exp2;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bank")
public class Bank {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int accountId;
	private String accountHolderName;
	private String accountType;
	private String branchName;
	private String ifscCode;
	private String accountStatus;
	private double accountBalance;
	public Bank() {
	}
	public Bank(String accountHolderName, String accountType, String branchName, String ifscCode,
			String accountStatus) {
		this.accountHolderName = accountHolderName;
		this.accountType = accountType;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.accountStatus = accountStatus;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	public String getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}
	public double getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}
	@Override
	public String toString() {
		return "Bank [accountId=" + accountId + ", accountHolderName=" + accountHolderName + ", accountType="
				+ accountType + ", branchName=" + branchName + ", ifscCode=" + ifscCode + ", accountStatus="
				+ accountStatus + ", accountBalance=" + accountBalance + "]";
	}
	
}
