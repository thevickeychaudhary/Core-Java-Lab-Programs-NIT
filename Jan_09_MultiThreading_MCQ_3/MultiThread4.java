package Jan_09_MultiThreading_MCQ_3;

public class MultiThread4 extends Thread
{
	public void run() {
		System.out.println(Thread.currentThread().getId()+" ");
		System.out.println(Thread.currentThread().getName()+" ");
	}
	public static void main(String[] args) {
		for(int i=0;i<10;i++)
		{
			MultiThread4 nit = new MultiThread4();
			nit.start();
		}
	}
}