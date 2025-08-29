package Jan_23_MultiThreading_MCQ;

public class Demo1 
{
	public static void main(String[] args) 
	{
		new Thread()
		{
			@Override
			public void run()
			{
				
				System.out.println("Naresh I Technologies");
				//System.out.println(isAlive());
				
			}
		}.start();
		
		System.out.println(new Thread().isAlive());
    }
}

