package workshop.account.entity;

public class Account {
	private String custId;
	private String acctId;
	private int balance;
	
	//default constructor
	public Account(){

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
	//TODO: 잔액 부족 처리
	public void withdraw(int amount) {
		this.balance -= amount;
	}
	
}
