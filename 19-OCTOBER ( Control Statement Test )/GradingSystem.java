/*
GradingSystem
Program 2 [ Set A ]


Write a switch statement that outputs the grade based on a numeric mark input by the user, 
following this grading scale:

91 to 100 ? A+
81 to 90 ? A
71 to 80 ? B+
61 to 70 ? B
51 to 60 ? C
41 to 50 ? D
Below 41 ? F

Test Case 1:
------------
Input: 95
Expected Output: A+
Explanation: 95 falls in the range of 91 to 100, so the grade should be A+.

Test Case 2:
--------------
Input: 85
Expected Output: A
Explanation: 85 is within the range of 81 to 90, so the grade should be A.

Test Case 3:
-------------
Input: 78
Expected Output: B+
Explanation: 78 falls in the range of 71 to 80, so the grade should be B+.
*/
import java.util.*;

public class GradingSystem
{
    public static void main(String [] args)
    {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter number :");
		int no = sc.nextInt();
		
		Marks(no);
		
		
    }
	
	public static void Marks(int no)
	{
        int grade= no/10;
		
		switch(grade)
		{
			case 10 :
		    case  9 : System.out.println("A+");
			          break;
			case  8 : if(no==80)
			         {
					   System.out.println("B+");
			         } 
					 else
	                 {
						  System.out.println("A");
					 }
			          break;
		    case  7 : if(no==70)
			         {
					   System.out.println("B");
			         } 
					 else
	                 {
						  System.out.println("B+");
					 }
			          break;
			case  6 : if(no==60)
			         {
					   System.out.println("C");
			         } 
					 else
	                 {
						  System.out.println("B");
					 }
			          break;
		    case  5 : if(no==50)
			         {
					   System.out.println("D");
			         } 
					 else
	                 {
						  System.out.println("C");
					 }
			          break;
			case  4 : if(no==40)
			         {
					   System.out.println("F");
			         } 
					 else
	                 {
						  System.out.println("D");
					 }
			          break;
					  
		    default : System.out.println("F");
			          break;			  
		}
	}
	
}