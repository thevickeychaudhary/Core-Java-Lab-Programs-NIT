

public class DigitNumbersSum
{
	public static void main(String [] args)
	{
		int x = Integer.parseInt(args[0]);
		
		
		int a = x/10;
		int b = x%10;
		int sum = a+b;
		
		System.out.print("Sum is : "+sum);
	}
	
}