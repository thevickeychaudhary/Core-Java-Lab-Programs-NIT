package Jan_07_Mcq_Multithreading;

class SimpleThread extends Thread 
{
   public SimpleThread(String str) 
	{
	super(str);
    }
    public void run() 
	{
	for (int i = 0; i < 10; i++) 
	{
	System.out.println(i + " " + getName());
    try 
	{
	sleep((int)(Math.random() * 1000));
	}
	catch (InterruptedException e) {}
	}
	System.out.println("DONE! " + getName());
    }
}
class Test5
{
public static void main (String args[]) 
    {
	SimpleThread t1 = new SimpleThread("J2EE");
	t1.start();
	SimpleThread t2 =  new SimpleThread("J2ME");
	t2.start();
    }
}
