package Jan_07_Mcq_Multithreading;

class MyThreadA extends Thread
{
	String s;
	
	
	public void run(String s) 
	{ System.out.println("MyThreadA.run()");
		this.s=s;
		for (;;) 
		{
			System.out.println("s will be printed :"+s);
		}
	}
}
class MyThreadB extends Thread 
{
	String t;
	public void run(String t) 
	{ 
		System.out.println("MyThreadB.run()");
		this.t=t;
		for (;;) 
		{
			System.out.println("t will be printed :"+t);
		}
	}
}
public class Test11
{
public static void main(String [] args) 
{
	System.out.println("Test11.main()");
  MyThreadA t1 = new MyThreadA();
  MyThreadB t2 = new MyThreadB();
  
  
		t1.start();
		//t1.run();
		t2.start();
		
	}
}