package Jan_23_MultiThreading_MCQ;

public class Demo6 extends Thread {
	
	@Override
	public void run() {
		if(Thread.currentThread().isDaemon()) 
		{
			System.out.println("Daemon thread Running");
		}
		else
			System.out.println("Normal Thread Running");
	}
	
	public static void main(String[] args) {
		
		
		Demo6 java = new Demo6();
		Demo6 java1 = new Demo6(); //setDaemon
		Demo6 java2 = new Demo6();
		Demo6 java3 = new Demo6();
		
		java1.setDaemon(true);
		
		java.start();
		java1.start();
		java2.start();
		java3.start();
		
    }
}
