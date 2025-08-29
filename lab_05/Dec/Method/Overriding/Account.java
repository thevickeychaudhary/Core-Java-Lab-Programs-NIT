package lab_05.Dec.Method.Overriding;

class Account
{
    String accountNumber;
    double balance;
    
	public Account(String accountNumber, double balance)
	{
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	public String getAccountNumber() {
		return this.accountNumber;
	}
	
	public double getBalance() {
		return this.balance;
	}

	public String generateStatement()
	{
		System.out.println("Account Number is "+accountNumber+" and account balance is "+balance);
		Account account =  new Account("09070001000429227",1200.00);
		return "account";
	}
    
    
}
