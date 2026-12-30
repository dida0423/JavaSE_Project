package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account {
	// 고객 번호
	private String custId;
	// 계좌 번호
	private String acctId;
	// 잔액
	private int balance;

	// default constructor
	public Account() {
		System.out.println("Account created");
	}

	// 생성자 중복 정의 Overloaded constructor
	public Account(String custId, String acctId, int balance) {
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
		
		System.out.println(this);
	}
	
	@Override
	public String toString() { // Overrides method of parent class
		return "고객번호 : "+ this.getCustId()+"\n계좌번호 : "+ this.getAcctId()+"\n잔액       : "+ this.getBalance();
	}

	// getter, setter method
	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getAcctId() {
		return acctId;
	}

	public void setAcctId(String acctId) {
		this.acctId = acctId;
	}

	public int getBalance() {
		return balance;
	}

	// 입금 출금
	public void deposit(int amount) {
		this.balance += amount;
	}

	public void withdraw(int amount) throws InsufficientBalanceException {
		if (amount > this.balance) throw new InsufficientBalanceException(
				"잔액이 부족합니다. 현재 잔액은 : ", this.balance);
		this.balance -= amount;
	}
}
