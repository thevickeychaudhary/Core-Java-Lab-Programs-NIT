package Jan_02_Exception_Mcq;

@SuppressWarnings("serial")
class InvalidPassword extends Exception
{
	InvalidPassword(String str) {
		super(str);
	}
}

public class Test2
{
	static void nit(String password) throws InvalidPassword
	{
		if(password.length()<5)
			throw new InvalidPassword("Invalid Password");
		else 
		{
			System.out.println("Valid Password");
		}
	}
	public static void main(String[] args) {
		try {
			nit("NareshIt");
		} catch (InvalidPassword e) {
			System.out.println("Exception "+e);
		}
		
	}
}