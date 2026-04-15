package Hexaware.com.SpringJDBCBank;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class CustomerDAO {
	 private JdbcTemplate jdbcTemplate;

	    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	    }

	    public void addCustomer(Customer c) {
	        jdbcTemplate.update("INSERT INTO customer VALUES (?, ?,?,?)", c.getCustId(), c.getCustName(),c.getAccNo(),c.getBalance());
	        System.out.println("Inserted!");
	    }

	    public void deposit(int accNo,double amt) {
	    	
	        jdbcTemplate.update("UPDATE customer SET balance=balance+? WHERE accNo=?",amt,accNo);
	        System.out.println("Amount deposited!");
	    }
	    public void withdraw(int accNo,double amt) {
	    	
	        jdbcTemplate.update("UPDATE customer SET balance=balance-? WHERE accNo=?",amt,accNo);
	        System.out.println("Amount withdrawn!");
	    }
	    
	    public void transfer(int fromAccNo, int toAccNo, double amt) {

	        int withdraw = jdbcTemplate.update(
	            "UPDATE customer SET balance = balance - ? WHERE accNo = ? AND balance >= ?",
	            amt, fromAccNo, amt
	        );

	        if (withdraw > 0) {
	            int deposit = jdbcTemplate.update(
	                "UPDATE customer SET balance = balance + ? WHERE accNo = ?",
	                amt, toAccNo
	            );

	            if (deposit > 0) {
	                System.out.println("Amount transferred successfully!");
	            } else {
	             
	                jdbcTemplate.update(
	                    "UPDATE customer SET balance = balance + ? WHERE accNo = ?",
	                    amt, fromAccNo
	                );
	                System.out.println("Transfer failed! Receiver account not found.");
	            }
	        } else {
	            System.out.println("Transfer failed! Insufficient balance or sender account not found.");
	        }
	    }

	   

	    public void showAll() {
	        List<Customer> list = jdbcTemplate.query(
	            "SELECT * FROM customer",
	            (rs, rowNum) -> new Customer(rs.getInt("custId"), rs.getString("custName"),rs.getInt("accNo"),rs.getDouble("balance"))
	        );

	        for (Customer c : list) {
	            System.out.println(c.getCustId()+" "+c.getCustName()+" "+c.getAccNo()+" "+c.getBalance());
	        }
	    }
}
