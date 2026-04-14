
public class CheckingAccount extends BankAccount {

	    private static final double FEE = 0.15; //Static 
	    
	    
	    //Part3 

	    public CheckingAccount(String name, double amount)
	    {
	        super(name, amount);

	        String newNumber = super.getAccountNumber() + "-10";
	        super.setAccountNumber(newNumber);
	    }
	    
	       
	    //part 4  Amount + FEE

	    @Override
	    public boolean withdraw(double amount)
	    {
	        amount = amount + FEE;
	        return super.withdraw(amount);
	    }
	}


