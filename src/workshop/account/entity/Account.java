package workshop.account.entity;
import workshop.account.exception.InsufficientBalanceException;

public class Account {
	private String custId;
	private String acctId;
	private int balance;
	
	//default constructor
	public Account() {}
	
	public Account(String custId, String acctId, int balance){
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
	}
	
	//getter setter setting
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
	
	//deposit method
	public void deposit(int amount) {
		this.balance += amount;
	}
	
	//withdraw method
	public void withdraw(int amount) throws InsufficientBalanceException {
		if(amount > this.balance) {
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재잔액은 = ", this.balance);
		}else {
			this.balance -= amount;
		}
	}
	
	@Override
	public String toString() {
		return "Account [custId="+custId+", " + "acctId="+acctId+", " + "balance="+balance+"]";
	}
	
}
