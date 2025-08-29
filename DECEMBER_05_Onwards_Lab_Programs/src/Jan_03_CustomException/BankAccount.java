package Jan_03_CustomException;

public class BankAccount implements Bank {
	@SuppressWarnings("unused")
	private long accountNumber;
	private double balance;

	public BankAccount(long accountNumber, double balance) 
	{
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	@Override
	public void deposit(double amount) throws InvalidAmountException
	{
		if (amount <= 0) {
			throw new InvalidAmountException();
		}
		else
		{
		this.balance = balance + amount;
		}
	}

	@Override
	public void withdraw(double amount) throws InsufficientFundsException, InvalidAmountException {
		
		if (amount <= 0) {
			throw new InvalidAmountException();
		}
		else if (this.balance<amount) 
		{
			throw new InsufficientFundsException();
		}
		else
		{
			this.balance=amount;
		}
		
	}

	@Override
	public void transfer(BankAccount toAccount, double amount)
			throws InsufficientFundsException, AccountNotFoundException {
		
		if (toAccount == null || toAccount.accountNumber<=0)
		{
			throw new AccountNotFoundException();
		}
		else if (amount > this.balance)
		{
			throw new InsufficientFundsException();
		}
		else if (amount <= 0) 
		{
			throw new InvalidAmountException();
		}
		else
		{
        this.withdraw(amount);
        toAccount.deposit(amount);
		System.out.println("Transfer Successfull");
		}
	}

	@Override
	public void applyloan(double amount) throws LoanNotAllowedException {
		if (amount > 50000) {
			throw new LoanNotAllowedException();
		}

		else if (amount <= 0)  
		{
			throw new InvalidAmountException();
		}
		else
		{
		this.deposit(amount);
		System.out.println("You are Eligible for loan");
		System.out.println("After getting loan balance : "+this.getBalance());
		this.balance = balance + amount;
		}
	}

	@Override
	public double getBalance() {
		return this.balance;
	}

	public long getAccountNumber() {
		// TODO Auto-generated method stub
		return this.accountNumber;
	}

}
