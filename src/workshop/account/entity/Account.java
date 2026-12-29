package workshop.account.entity;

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
		
		showAccount();
	}
	
	public void showAccount() {
		System.out.println("고객번호 : "+ account.getCustId());
		System.out.println("계좌번호 : "+ account.getAcctId());
		System.out.println("잔액       : "+ account.getBalance());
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

	public void withdraw(int amount) {
		this.balance -= amount;
	}
}
