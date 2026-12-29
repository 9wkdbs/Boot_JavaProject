package workshop.account.control;
import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		Account account = new Account("A1100","221-22-3477",100000);
		
		System.out.println("고객번호: "+account.getCustId());
		System.out.println("계좌번호: "+account.getAcctId());
		System.out.println("잔액: "+account.getBalance());
		account.deposit(10000);
		System.out.println("잔액: "+account.getBalance());
		
		try {
			account.withdraw(1000000);
			System.out.println("잔액: "+account.getBalance());
		}catch(InsufficientBalanceException e) { 
			System.out.println(e.getMessage() + e.getCurrentBalance());
		}
		
		System.out.println("end of p");
	}
}
