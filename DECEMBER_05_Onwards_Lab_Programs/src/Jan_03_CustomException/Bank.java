package Jan_03_CustomException;

public interface Bank 
{
	void deposit(double amount) throws InvalidAmountException;
	
    void withdraw(double amount) throws InsufficientFundsException,InvalidAmountException;
    
    void transfer(BankAccount toAccount, double amount) throws InsufficientFundsException, AccountNotFoundException, InvalidAmountException; 
    
    void applyloan(double amount) throws LoanNotAllowedException, InvalidAmountException;
    
    double getBalance();
    
}
