package Jan_23_MultiThreading_MCQ;

public class Demo8 extends Thread {
	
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
		
		Demo8 java = new Demo8();
		java.start();
		java.display();
		java.sleep(1000);
		java.display1();
    }
}