package Jan_09_MultiThreading_MCQ_3;

public class Test1 implements Runnable
{
	public static void main(String[] args) throws InterruptedException {
		Thread thread = new Thread(new Test1());
		thread.start();
		System.out.println("nit ");
		thread.join();
		System.out.println("google ");
	}
	@Override
	public void run() {
		System.out.println("NareshIT");
	}
}