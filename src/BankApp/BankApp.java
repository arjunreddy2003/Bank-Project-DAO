package BankApp;

import java.util.Scanner;

import Bank.DTO.Bank;
import BankDAO.BankDAO;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter 1 for account creation : ");
		System.out.println("Enter 2 for details : ");
		System.out.println("Enter 3 for check balance : ");
		System.out.println("Enter 4 for deposit : ");
		System.out.println("Enter 5 for withdraw : ");
		System.out.println("Enter 6 for pin change : ");
		System.out.println("Enter 7 to transfor the amount : ");
		System.out.println("Enter 8 for exit : ");
		Scanner sc = new Scanner(System.in);
		int option = sc.nextInt();
		Bank b = new Bank();
		switch (option) {
		case 1:
			sc.nextLine();
			System.out.println("Enter the name : ");
			String name = sc.next();
			System.out.println("Enter the phone number : ");
			String phone = sc.next();
			System.out.println("Enter the email : ");
			String email = sc.next();
			System.out.println("Enter the intial deposit : ");
			int bal = sc.nextInt();
			System.out.println("Enter the pin : ");
			String pin = sc.next();
			b.setName(name);
			b.setPhone(phone);
			b.setEmail(email);
			b.setBalance(bal);
			b.setPin(pin);
			boolean res=BankDAO.createAccount(b);
			if(res) {
				System.out.println("Happy to have " + name + "here ");
				System.out.println("Thank you for account creation ");
			}
			else {
				System.out.println("Accoun creation is failed ");
			}
			break;
			
		case 2:
			System.out.println("Enter the account number : ");
			int acno = sc.nextInt();
			System.out.println("Enter the password : ");
			pin=sc.next();
			b.setAccno(acno);
			b.setPin(pin);
			Bank user = BankDAO.getDetails(b);
			System.out.println("Name is : "+ user.getName());
			System.out.println("Email is : "+user.getEmail());
			System.out.println("Phone is : "+user.getPhone());
			System.out.println("Balance is : "+user.getBalance());
			break;
			
		case 3:
			System.out.println("Enter the account nummer : ");
			int acno1 = sc.nextInt();
			System.out.println("Enter the pin : ");
			String pin1 = sc.next();
			b.setAccno(acno1);
			b.setPin(pin1);
			Bank user1=BankDAO.getDetails(b);
			System.out.println("Balance = ");
			System.out.println(user1.getBalance());
			break;
		case 4:
			System.out.println("Enter the account nummer : ");
			int acno11 = sc.nextInt();
			System.out.println("Enter the amount to deposit : ");
			bal=sc.nextInt();
			if(bal>0) {
				int oldBal = BankDAO.getBal(acno11);
				int newbal = oldBal + bal;
				int upbal=BankDAO.updatebal(acno11, newbal);
				if(upbal>0) {
					System.out.println("deposit success full ");
				}
				else {
					System.out.println("Deposit is failed ");
				}
			}
			else {
				System.out.println(" deposit amount should be greater than 0 ");
			}
			break;
			
		case 5:
			System.out.println("Enter the account number : ");
			int ac = sc.nextInt();
			System.out.println("Enter the password : ");
			pin=sc.next();
			b.setAccno(ac);
			b.setPin(pin);
			user = BankDAO.getDetails(b);
			if(user!=null) {
				System.out.println("Enter the withdraw amount ");
				int withamt=sc.nextInt();
				if(withamt<=user.getBalance()) {
					int upbal=user.getBalance()-withamt;
					int a = BankDAO.updatebal(ac, upbal);
					if(a>0) {
						System.out.println("withdraw amount is success " + withamt);
					}
					else {
						System.out.println("insufficient balance ");
					}
					
				}
				else {
					System.out.println("no such account found");
				}
			}
			break;
		case 6:
			System.out.println("Enter the account number : ");
			int ac1 = sc.nextInt();
			System.out.println("Enter the password : ");
			pin=sc.next();
			b.setAccno(ac1);
			b.setPin(pin);
			user= BankDAO.getDetails(b);
			if(user!=null) {
				System.out.println("enter the new pin ");
				String npin = sc.next();
				int up=BankDAO.updtpin(b.getAccno(),npin);
				if(up>0) {
					System.out.println("updation success ");
				}
				else {
					System.out.println("updation failed");
				}
			}
			else {
				System.out.println("no such account found");
			}
			break;
			 
		case 7:
			System.out.println("Enter the beneficiary account number : ");
			int bAcno = sc.nextInt();
			System.out.println("Enter the amount tp Transfer : ");
			int tAmt = sc.nextInt();
			System.out.println("Enter the your account number : ");
			acno = sc.nextInt();
			System.out.println("Enter the pin ");
			pin = sc.next();
			b.setAccno(acno);
			b.setPin(pin);
			Bank beuser = BankDAO.getBeneAcc(bAcno);
			user=BankDAO.getDetails(b);
			int tran=0;
			if(user!=null) {
				if(beuser!=null) {
					if(user.getBalance()>=tAmt) {
						int bbal=beuser.getBalance()+tAmt;
						int ubal=user.getBalance()-tAmt;
						
						tran=BankDAO.updatebal(bAcno, bbal);
						BankDAO.updatebal(acno, ubal);
						if(tran>0) {
							System.out.println("transaction is success for " + beuser.getName());
						}
						else {
							System.out.println("transaction is failed");
						}
			}
					else {
						System.out.println("Insufficient balancee ..");
						}
					
		}
				else {
					System.out.println("no such bene found");
					}
		
	}
			
			else {
				System.out.println("use not found ");
			}
			break;
       }
	}
}

