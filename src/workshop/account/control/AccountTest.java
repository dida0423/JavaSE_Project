package workshop.account.control;

import workshop.account.entity.Account;

public class AccountTest {
	public static void main(String[] args) {
		// Account 객체 생성
		Account account = new Account();
		account.setCustId("A1100");
		account.setAcctId("221-22-3477");
		account.deposit(100000);
		account.withdraw(1000);
		

	}
}
