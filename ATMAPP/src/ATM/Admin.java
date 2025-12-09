package ATM;
import java.util.Scanner;

public class Admin {
	private static final String adminPin = "1810";
	String acno="SBI100";

    public boolean login(String pin) {
        return adminPin.equals(pin);
    }
    
    Scanner scr = new Scanner(System.in);
    
    public int addAccount(Account[] accounts, int count) {
    	if(count>=accounts.length) {
    		System.out.println(Colors.BLUE+"Cannot add more accounts. Limit reached"+Colors.RESET);
    		return count;
    	}  
    	
    	System.out.print("Enter Username: ");
    	String userName = scr.next();
    	System.out.print("Enter Location: ");
    	String location = scr.next();
    	System.out.print("Enter PIN: ");
    	String pin = scr.next();
    	String acn=acno+(++Main.count);
    	double balance;
        while(true) {
            System.out.print("Enter Balance: ");
            balance = scr.nextDouble();
            if(balance >= 100) {
                break;
            } else {
                System.out.println(Colors.RED+"Minimum balance must be 100."+Colors.RESET);
            }
        }
    	
    	accounts[count] = new Account(userName, location, acn, pin, balance);
    	System.out.println(Colors.GREEN+"Account created Successfully..!"+Colors.RESET);
    	return count+1;
    }

    public void viewAllAccount(Account[] accounts, int count) {
    	if(count==0) {
    		System.out.println(Colors.BLUE+"No Accounts"+Colors.RESET);
    	} else {
    		for(int i=0;i<count;i++) {
    			Account acc = accounts[i];
    			if(acc!=null) {
    				System.out.println("Account Number: "+acc.getaccountNumber()+" User name: "+acc.getusername()+" Location: "+acc.getlocation()+" Balance: "+acc.getbalance());
    			}
    		}
    	}
    }
    
    public int deleteAccount(Account[] accounts, int count, String accountNumber) {
    	if(count == 0) {
            System.out.println(Colors.BLUE+"No accounts to delete."+Colors.RESET);
            return count;
        }
    	boolean found = false;
    	for(int i=0;i<count;i++) {
    		if(accounts[i].getaccountNumber().equals(accountNumber)) {
    			for(int j=i; j<count-1;j++) {
    				accounts[j]=accounts[j+1];
    			} 
    			accounts[count-1]=null;
    			count--;
    			System.out.println(Colors.GREEN+"Account deleted successfully..!"+Colors.RESET);
    			found=true;
    			break;
    		}
    	}
    	if(!found) {
    		System.out.println(Colors.RED+"Account not found..!"+Colors.RESET);
    	}
    	return count;
    }    
}

