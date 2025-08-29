package lab_05.Dec.Method.Overriding;

class SavingAccount extends Account
{
	double interestRate;
    public SavingAccount(String accountNumber, double balance,double interestRate)
    {
		super(accountNumber, balance);
		this.interestRate=interestRate;
		
	}
	@Override
	public String generateStatement() {
		
	    super.generateStatement();
	    System.out.println("interest rate is "+interestRate);
	    SavingAccount ac = new SavingAccount("74844",3456.00,2.5);
	    return "ac";
	
	}
    
	
    
}
