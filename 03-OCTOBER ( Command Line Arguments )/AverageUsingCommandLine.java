/*
3) Write a program to find the sum and average of three numbers 
where  number must be taken from command line argument.
*/
public class AverageUsingCommandLine
{
	public static void main(String args [])
	{
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		
		int sum = a+b+c;
		float avg = (float)sum/3;
		
		System.out.print("Sum is : "+sum+" and Average is : "+avg);
		
		
	}
}