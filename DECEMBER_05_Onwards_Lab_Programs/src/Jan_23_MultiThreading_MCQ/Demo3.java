package Jan_23_MultiThreading_MCQ;

public class Demo3 {
	public static void main(String[] args) {
		new Thread(()-> 
		System.out.println("Naresh I Technologies")).start();
    }
}