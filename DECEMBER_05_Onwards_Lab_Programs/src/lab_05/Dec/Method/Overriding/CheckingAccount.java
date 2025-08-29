package lab_05.Dec.Method.Overriding;

class CheckingAccount extends Account
{
	double overLimit;


	public CheckingAccount(String accountNumber, double balance,double overLimit) {
		super(accountNumber, balance);
		this.overLimit=overLimit;

     }


	@Override
	public String generateStatement() {
		
		 super.generateStatement();
		 System.out.println(" OverLimit is "+overLimit);
		 CheckingAccount ca =  new CheckingAccount("985757",87555.00,3000.00);
		 return "ca";
	}
	
}