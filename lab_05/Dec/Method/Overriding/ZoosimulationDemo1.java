package lab_05.Dec.Method.Overriding;

public class ZoosimulationDemo1 {

	public static void main(String[] args) 
	{
	   Mammal mammal = new Mammal("Lion",true);	
	   mammal.makeSound();
	   mammal.reproduce();
	   mammal.nurseYoung();
	   
	   Bird bird =  new Bird("Eagle",true);
	   bird.makeSound();
	   bird.reproduce();
	   bird.buidNest();

	}

}
