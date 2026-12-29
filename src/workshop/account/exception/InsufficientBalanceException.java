package workshop.account.exception;

// Account의 잔액(balance)이 부족할 때 사용되는 사용자정의 Exception 클래스
public class InsufficientBalanceException extends Exception{
	private int currentBalance;
	
	public InsufficientBalanceException(String errorMessage, int currentBalance) {
		super(errorMessage); // 부모 클래스의 생성자를 호출한다
		this.currentBalance = currentBalance;
	}
	
	public int getCurrentBalance() {
		return currentBalance;
	}

}
