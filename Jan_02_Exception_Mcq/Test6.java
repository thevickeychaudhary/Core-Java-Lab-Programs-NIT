package Jan_02_Exception_Mcq;

@SuppressWarnings("serial")
class Age6 extends Exception
{
	Age6(String str) {
		super(str);
	}
}
public class Test6 
{
	static void nit(int age) throws Age
	{
		if(age<18)
			throw new Age("Not for Vote");
		else 
		{
			System.out.println("Vote");
		}
	}
	public static void main(String[] args) {
		try {
			nit(19);
		} catch (Age e) {
			System.out.println("Exception "+e);
		}finally {
			System.out.println("Vote count");
		}
	}
}