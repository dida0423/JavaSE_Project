package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		// Account 객체 생성
		Account account = new Account();
		account.setCustId("A1100");
		account.setAcctId("221-22-3477");
		account.deposit(100000);
//			account.withdraw(1000);

		Account account2 = new Account("A2100", "221-22-4577", 10000);
		System.out.println(account2);
		// workshop.account.entity.Account@2a139a55 : uses toString() of parent class =
		// Object class

		try {
			// withdraw() 호출
			System.out.println("20000원 출금 요청");
			account2.withdraw(20000);
			System.out.println(account2);
		} catch (InsufficientBalanceException e) {
			System.err.println("Error 메시지 " + e.getMessage() + " " + e.getCurrentBalance());
		}
	}
}
