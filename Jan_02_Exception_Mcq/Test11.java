package Jan_02_Exception_Mcq;

class Student11{    
	void message() throws Exception{  // line 1
		System.out.println("Hai Student");  
		}    
	}    
	    
class Faculty11 extends Student11{    
	void message() {  // line 2
		System.out.println("hai faculty");  
		}
}

public class Test11 
{
	public static void main(String args[]) {    
	   Student11 nit = new Faculty11();    
	     
	   try {    
	   nit.message();    
	   }  
	   catch (Exception e){}   
	  
	  }    
}