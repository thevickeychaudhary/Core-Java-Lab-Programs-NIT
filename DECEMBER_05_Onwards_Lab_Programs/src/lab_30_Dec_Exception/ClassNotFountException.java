package lab_30_Dec_Exception;

import java.util.*;

class ClassNotFoundDemo
{
	 String str;

	public ClassNotFoundDemo(String str) throws ClassNotFoundException
	{
	    this.str=str;
	    
	    Class.forName(str);
	}
}



public class ClassNotFountException
{
    public static void main(String args[])
    {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter class name : ");
        String str = sc.nextLine();
        
        try {
			ClassNotFoundDemo d = new ClassNotFoundDemo(str);
			System.out.println(str);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("Main method ended");
    }
}
