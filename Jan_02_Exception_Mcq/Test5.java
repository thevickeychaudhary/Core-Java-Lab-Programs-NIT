package Jan_02_Exception_Mcq;

@SuppressWarnings("serial")
class Ages extends Exception
{
	public Ages()
	{
		super();
	}
}
public class Test5
{
	public static void main(String[] args) {
		try {
			throw new Ages();
		} catch (Ages e) {
			System.out.println("Exception "+e.getMessage());
		}
		
	}
}