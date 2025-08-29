/*
1) Write a program to find out the cube of a number 
where number must be    taken from command line argument.
*/

public class CubeUsingCommanLine
{
	public static void main(String [] args)
	{
		int x = Integer.parseInt(args[0]);
        
		int cube = x*x*x;
		
		System.out.print("Cube is : "+cube);
	}
}