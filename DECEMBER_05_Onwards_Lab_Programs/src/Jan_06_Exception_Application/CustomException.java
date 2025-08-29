package Jan_06_Exception_Application;

@SuppressWarnings("serial")
class InsufficientQuantityException extends Exception
{
	public InsufficientQuantityException(String msg)
	{
		super(msg);
	}
}

@SuppressWarnings("serial")
class InvalidProductException extends RuntimeException
{
	public InvalidProductException(String msg)
	{
		super(msg);
	}
}

public class CustomException
{

}
