package Hexaware.com.SpringJDBCBank;

public class Customer {
	private int custId;
	private String custName;
	private int accNo;
	private double balance;
	public int getCustId() {
		return custId;
	}
	public String getCustName() {
		return custName;
	}
	public int getAccNo() {
		return accNo;
	}
	public double getBalance() {
		return balance;
	}
	public void setCustId(int custId) {
		this.custId = custId;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public Customer(int custId, String custName, int accNo, double balance) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.accNo = accNo;
		this.balance = balance;
	}
	public Customer() {
		super();
	}
	
}
