package lab_31_Dec_EcxeptionHandling;

import java.util.*;
class ParentClass
{
	public void loadingClass(String p) throws ClassNotFoundException
	{
		Class.forName(p);
		
	}
}

class ChildClass extends ParentClass
{
    public void loadingcClass(String p) throws ClassNotFoundException
    {
    	if(p=="" || p==null)
    	{
    		throw new IllegalArgumentException("Class Name cannot be emptty");
    	}
       super.loadingClass(p);
       
    }
}

public class MultipleDemo 
{
     public static void main(String args[])
     {
    	 ChildClass c = new ChildClass();
    	 Scanner sc = new Scanner(System.in);
    	 
    	 try(sc) 
    	{
    		String p = sc.nextLine();
			c.loadingcClass(p);
			System.out.println("Class Loaded Succesfully ");
		} 
    	 catch (ClassNotFoundException e) 
    	 {
			System.out.println("Error loading class in ChildClass. Converting to unchecked exception.\r\n"
					+ "Exception caught: Unchecked Exception: RuntimeException from ChildClass");
			//e.printStackTrace();
		}
    	 catch(IllegalArgumentException e)
    	 {
    		 System.out.println("Exception Caught : "+e.getMessage());
    	 }
     }
}
