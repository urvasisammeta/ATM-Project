package ATM;

import java.util.Scanner;

public class AccountLogin {
	
	
	Scanner sc=new Scanner(System.in);
	public void userlogin(Account[] accounts,int count) {
		int attempts=0;
		Account user = null;
	    while (attempts < 3 && user == null) {
	    	try {
	    			System.out.println("ENTER ACCOUNT NUMBER:");
	    			String accountNumber = sc.nextLine();

	    			System.out.println("ENTER PIN:");
	    			String pin = sc.nextLine();

	    			user = checkUserLogin(accountNumber, pin, accounts, count);
	    	}catch(InvalidAccountNumberException e) {
	        	if (user == null) {
	            attempts++;
	            System.out.println(e.getMessage()+"INVALID LOGIN. Attempts left: " + (3-attempts));
	            e.printStackTrace();
	            if (attempts == 3) {
	                System.out.println("Maximum login attempts exceeded over");
	                return; 
	            }
	        }
	    }
		if(user!=null) {
			boolean run=true;
			while(run) {
				System.out.println("1.Deposit");
				System.out.println("2.withdraw");
				System.out.println("3.CheckBalance");
				System.out.println("4.Logout");
				System.out.println("choose(1-4)options:");
				int option=sc.nextInt();
				switch(option) {
				case 1:
					try {
							deposit(user);
					}catch(InvalidDepositException e){
						System.out.println(e.getMessage());
						e.printStackTrace();
					}
					break;
				case 2:
					try {
							withdraw(user);
					}catch(InvalidWithdrawException e) {
						e.printStackTrace();
					}catch(InsufficientBalanceException e) {
						e.printStackTrace();
					}
					break;
				case 3:
					checkBalance(user);
					break;
				case 4:
					System.out.println("LOGOUT SUCCESSFULLY:");
					run=false;
					break;
				default:
					System.out.println("INVAILD CHOICE..CHOOSE IN BETWEEN 1 TO 4 OPTIONS:");
				}
				
			}
		}else {
			System.out.println("INVAILD LOGIN....");
		}
	}
	}
	
	
	
	//account login
	public Account checkUserLogin(String accountNumber, String pin, Account[] accounts, int count) throws InvalidAccountNumberException {
		for(int i=0; i<count; i++) {
			if(accounts[i].getaccountNumber().equals(accountNumber) && accounts[i].getpin().equals(pin)) {
				System.out.println("Login successfully..!");
				return accounts[i];
			}
		}
		throw new InvalidAccountNumberException("Invalid login...");
		
	}
	
	public void deposit(Account user)throws InvalidDepositException{
		System.out.println("Enter amount to deposit: ");
		double amount = sc.nextDouble();
		if(amount>0) {
			user.setbalance(user.getbalance()+amount);
			System.out.println("Deposited "+amount+" successfully..!");
		} else {
			throw new InvalidDepositException("Invalid amount to deposit.");
		}
	}
	
	public void withdraw(Account user) throws InvalidWithdrawException, InsufficientBalanceException {
	    System.out.println("Enter amount to withdraw: ");
	    double amount = sc.nextDouble();

	    if (amount <= 0) {
	        throw new InvalidWithdrawException("Invalid withdraw amount. Must be greater than 0.");
	    } else if (amount > user.getbalance()) {
	        throw new InsufficientBalanceException("Insufficient Balance! Your current balance is: " + user.getbalance());
	    } else {
	        user.setbalance(user.getbalance() - amount);
	        System.out.println("Withdraw " + amount + " successfully..!");
	    }
	}
	
	public void checkBalance(Account user) {
		System.out.println("Your Balance: "+user.getbalance());
	}

	
	
	
}
