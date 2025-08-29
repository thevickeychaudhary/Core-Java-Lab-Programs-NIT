import java.util.*;
class PrintTable 
{
	public static void main(String[] args) 
	{
		int mul=0;
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter your number :");
		int no = sc.nextInt();
		
		System.out.println(no+" table is :");
		for(int i=1;i<=10;i++)
		{
		  mul=no*i;
		  System.out.println(mul);
		}
		
		
	}
}
