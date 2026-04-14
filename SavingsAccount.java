
public class SavingsAccount extends BankAccount {

	    private double rate = 0.025;
	    private int savingsNumber = 0;
	    private String accountNumber;

	  
	    //Part 1 
	    
	    public SavingsAccount(String name, double amount)
	    {
	        super(name, amount);

	        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	    }

	    	    
	    //Part 3 
	    public void postInterest()
	    {
	        double interest = getBalance() * rate / 12;
	        deposit(interest);
	    }
	    

	    //Part 4 

	    @Override
	    public String getAccountNumber()
	    {
	        return accountNumber;
	    }
	    


	    public SavingsAccount(SavingsAccount oldAccount, double amount)
	    {
	        super(oldAccount, amount);

	        this.savingsNumber = oldAccount.savingsNumber + 1;
	        this.accountNumber =
	                super.getAccountNumber() + "-" + this.savingsNumber;
	    }
	}

