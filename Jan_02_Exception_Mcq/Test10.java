package Jan_02_Exception_Mcq;

class Student10{    
	void message() throws Exception{  // line 1
		System.out.println("Hai Student");  
		}    
	}    
class Faculty10 extends Student10{    
	void message()throws Exception {  // line 2
		System.out.println("hai faculty");  
		}
}

public class Test10
{
	public static void main(String args[]) {    
	   Student nit = new Faculty();    
	     
	   try {    
	   nit.message();    
	   }  
	   catch (Exception e){}   
	  
	  }    
}