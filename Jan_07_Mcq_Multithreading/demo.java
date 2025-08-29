package Jan_07_Mcq_Multithreading;

class test77 
{
	static String name;
	static int id;
	
//	public test77(String name,int id)
//	{
//		this.name=name;
//		this.id=id;
//	}
	
	static void roaming(String name,int id)
	{
		System.out.println(name+" id is "+id);
	}
	 
	
	
}
public class demo {

	static void run()
	{
		System.out.println(" Gaurav is running");
	}
	
	
	
	public static void main(String[] args) 
	{

//      test77 t77 = new test77("Gaurav",1);
//      test77 t90 = new test77("Navneet",2);
//      test77 t91 = new test77("Vicky",3);
      
      test77.roaming("vicky",1);   // non - static method
      test77.roaming("G",2);   // non - static method
      test77.roaming("V",3);   // non - static method
      
      //run();   // static method
      
      

	}

}
