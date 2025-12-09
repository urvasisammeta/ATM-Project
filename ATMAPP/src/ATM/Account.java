package ATM;


public class Account {
	private String username;
    private String location;
    private String accountNumber;
    private String pin;
    private double balance;
    
    public Account(String username,String location,String accountNumber,String pin,double balance) {
    	this.username=username;
    	this.location=location;
    	this.accountNumber=accountNumber;
    	this.pin=pin;
    	this.balance=balance;
    }
    
    public String getusername() {
    	return username;
    }
    public String getlocation() {
    	return location;
    }
    public String getaccountNumber() {
    	return accountNumber;
    }
    public String getpin() {
    	return pin;
    }
    public double getbalance() {
    	return balance;
    }
    
    public void setusername(String username) {
    	if(username!=null && username.trim().isEmpty()) {
    		this.username=username;
    	}else {
    	System.out.println("INVAILD TRY AGAIN....");
    	}
    }
    
    public void setlocation(String location) {
    	if(location!=null) {
    	this.location=location;
    }else {
    	System.out.println("InVAILD LOCATION...");
    	}
    }
    
    
    public void setaccountNumber(String accountNumber) throws InvalidAccountNumberException{
    	if(accountNumber!=null) {
    		this.accountNumber=accountNumber;
    	}else {
    		throw new InvalidAccountNumberException("Exception:INVAILD ACCOUNTNUMBER...");
    	}
    }
    
    
    public void setpin(String pin) {
    	if(pin!=null && pin.trim().isEmpty()){
    	this.pin=pin;
    }else {
    	System.out.println("INVAILD PIN ENTERED");
    	}
    }
    
    
    public void setbalance(double balance) {
    	if(balance>0) {
    	this.balance=balance;
    }else {
    	System.out.println("INVAILD BALANCE...");
    	}
    }
 

}