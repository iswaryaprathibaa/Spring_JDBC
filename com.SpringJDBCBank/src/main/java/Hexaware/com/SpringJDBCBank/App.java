package Hexaware.com.SpringJDBCBank;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
	  @SuppressWarnings("resource")
	  ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

	        CustomerDAO dao = (CustomerDAO) context.getBean("CustomerDAO");

	        Scanner sc = new Scanner(System.in);
	        int ch;
	         do{
	        	System.out.println("Menu Options");
	        	System.out.println("1.Add New Customer");
	        	System.out.println("2.Deposit Amount");
	        	System.out.println("3.Withdraw Amount");
	        	System.out.println("4.Transfer Amount");
	        	System.out.println("5.Show All Customers");
	        	System.out.println("6.Exit");
	            ch = sc.nextInt();

	            switch (ch) {
	                case 1:
		                {
		                    System.out.print("ID: ");
		                    int id = sc.nextInt();
		                    System.out.print("Name: ");
		                    String name = sc.next();sc.nextLine();
		                    System.out.println("Account Number:");
		                    int accNo=sc.nextInt();
		                    System.out.println("Balance:");
		                    double bal=sc.nextDouble();
		                    Customer c=new Customer(id,name,accNo,bal);
		                    dao.addCustomer(c);
		                    break;
		                }

	                case 2:
		                {
		                	int accNo=sc.nextInt();
		                	double amt=sc.nextDouble();
		                    dao.deposit(accNo,amt);
		                    break;
		                }

	                case 3:
	                {
	                	int accNo=sc.nextInt();
	                	double amt=sc.nextDouble();
	                    dao.withdraw(accNo,amt);
	                    break;
	                }

	                case 4:
	                {
	                	int fromAcc=sc.nextInt();
	                	int toAcc=sc.nextInt();
	                	double amt=sc.nextDouble();
	                	dao.transfer(fromAcc, toAcc, amt);
	                	break;
	                }

	                case 5:
		                {
		                	dao.showAll();
		                    break;
		                }

	                case 6:
	                    System.exit(0);
	            }
	        }while(ch!=5);
	         sc.close();
  }
}
