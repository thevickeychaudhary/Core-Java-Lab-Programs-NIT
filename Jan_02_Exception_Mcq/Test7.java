package Jan_02_Exception_Mcq;

class Student{    
	void message()throws ArithmeticException {  //line 1
		System.out.println("Hai Student");  
		}    
	}    
class Faculty extends Student{    
	void message()throws RuntimeException {  // line 2
		System.out.println("hai faculty");  
		}
}
public class Test7 
{
	public static void main(String args[]) {    
	   Student nit = new Faculty();    
	     
	   try {    
	   nit.message();    
	   }  
	   catch (Exception e){}   
	  
	  }    
} 