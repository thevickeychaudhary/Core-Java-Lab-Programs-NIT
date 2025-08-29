package Jan_22_Petrol_Pump;

public class PetrolPumpMain {

	public static void main(String[] args) throws InterruptedException 
	{
		PetrolPump p =  new PetrolPump();
		
//		Car[] cars = 
//			{
//			  new Car("BMW",p),
//			  new Car("Suzuki",p),
//			  new Car("MG",p),
//			  
//			};
		
		Car car1 = new Car("BMW",p);
		Car car2 = new Car("Suzuki",p);
		Car car3 = new Car("MG",p);
		
		
		Thread t1 = new Thread(car1);
		Thread t2 = new Thread(car2);
		Thread t3 = new Thread(car3);
		
		t1.start();
		t1.join();
		t2.start();
		t2.join();
		t3.start();
		t3.join();
		
		
//		Thread[] threads = new Thread[cars.length];
//		
//	   
//        for (int i = 0; i < cars.length; i++) 
//        {
//            threads[i] = new Thread(cars[i]);
//            threads[i].start();
//            
//            try
//            {
//				threads[i].join();
//			} 
//            catch (InterruptedException e) 
//            {
//				
//            	 System.out.println("Main thread was interrupted.");
//			}
//            
//        }

//        
//        for (Thread thread : threads)
//        {
//            try 
//            {
//                thread.join();
//            }
//            catch (InterruptedException e)
//            {
//                System.out.println("Main thread was interrupted.");
//            }
//        }

       
        System.out.println("All cars have completed refilling.");

	}

}
