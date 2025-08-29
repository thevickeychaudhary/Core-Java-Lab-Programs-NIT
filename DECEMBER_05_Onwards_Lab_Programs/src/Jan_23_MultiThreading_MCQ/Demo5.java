package Jan_23_MultiThreading_MCQ;

public class Demo5 extends Thread
{
	public static void main(String[] args) {
		if(Thread.currentThread().isDaemon()) 
		{
			System.out.println("Daemon thread Running");
		}
		else
			System.out.println("Normal Thread Running");
		
		Demo5 java = new Demo5();
		Demo5 java1 = new Demo5(); //setDaemon
		Demo5 java2 = new Demo5();
		Demo5 java3 = new Demo5();
		
		java1.setDaemon(true);
		
		java.start();
		java1.start();
		java2.start();
		java3.start();
		
    }
}