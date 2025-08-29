package Jan_09_MultiThreading_MCQ_3;

public class MultiThread5 extends Thread
{
	public void run() {
		System.out.println(Thread.currentThread().getId());
	}
	public static void main(String[] args) {
		MultiThread5 nit = new MultiThread5();
		for(int i=0;i<10;i++)
		{
			nit.start();
		}
	}
}