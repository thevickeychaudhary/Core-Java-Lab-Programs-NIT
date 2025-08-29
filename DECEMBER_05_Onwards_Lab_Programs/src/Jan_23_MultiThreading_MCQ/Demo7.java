package Jan_23_MultiThreading_MCQ;

public class Demo7 extends Thread {
	
	public void display() {
		for(int a=0;a<5;a++) 
		{
			System.out.println("display");
		}
	}
	
	public void display1() {
		for(int a=0;a<5;a++) 
		{
			System.out.println("display1");
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		Demo7 java = new Demo7();
		java.start();
		java.display();
		java.wait();
		java.display1();
    }
}